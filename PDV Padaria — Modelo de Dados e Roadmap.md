# PDV Padaria — Modelo de Dados e Roadmap

Nov 7, 2026 · @Jean

## Decisões do modelo

A versão 1 mantém o estoque no próprio produto (`stock_quantity`) e deixa lotes para a versão 2. O backend já está assim, o cadastro fica simples, e lote com vencimento exige uma regra de baixa (FEFO: primeiro que vence, primeiro que sai) que só faz sentido depois que a venda funcionar.

- **Nomes em inglês, iguais ao código** (`tb_product`, `stock_quantity`). O ER em português do README e do Requisitos.md passa a ser substituído por este.
- **UUID como chave primária** em todas as tabelas, como você já faz.
- **Dinheiro sempre `BigDecimal`** no Java e `DECIMAL(10,2)` no banco. Inclui o `unit_price` do item de venda, que hoje está como `Double`.
- **Categoria obrigatória** no produto, referenciada por `category_id`. Só o ADMIN cria categorias; o cadastro de produto apenas escolhe uma existente.
- **Exclusão lógica**: produto, categoria e usuário têm `active`. Nada que já apareceu numa venda é apagado. Sugestão: renomear o `status` atual do produto para `active`, que diz o que significa.
- **Preço congelado na venda**: o item guarda `unit_price` do momento da venda, porque o preço do produto muda depois.
- **Venda cancelável**: a venda tem `status` (`COMPLETED`, `CANCELLED`). Cancelar devolve o estoque em vez de apagar o registro.
- **Estoque mínimo**: o produto ganha `min_stock`, que alimenta o card "Abaixo do mínimo" da tela.
- **Versão 2**: `tb_product_batch` (lote e vencimento) e `tb_stock_movement` (entradas, vendas, perdas e ajustes, com quem fez). A movimentação é o que dá auditoria ao estoque.

## Diagrama ER

Cinco tabelas na versão 1; a versão 2 acrescenta lotes e movimentação de estoque sem mudar as tabelas existentes.

### Versão 1 (comece por aqui)

```mermaid
erDiagram
    TB_USER {
        uuid id PK
        string name
        string email UK
        string password_hash
        string role "ADMIN | OPERATOR"
        boolean active
        datetime created_at
    }

    TB_CATEGORY {
        uuid id PK
        string name UK
        string description
        boolean active
    }

    TB_PRODUCT {
        uuid id PK
        string barcode UK
        string name
        decimal price
        int stock_quantity
        int min_stock
        boolean active
        uuid category_id FK
    }

    TB_SALE {
        uuid id PK
        datetime created_at
        decimal total_amount
        string payment_method "CASH | PIX | CREDIT_CARD | DEBIT_CARD | VOUCHER"
        string status "COMPLETED | CANCELLED"
        uuid user_id FK
    }

    TB_SALE_ITEM {
        uuid id PK
        uuid sale_id FK
        uuid product_id FK
        int quantity
        decimal unit_price
        decimal subtotal
    }

    TB_USER ||--o{ TB_SALE : "registra"
    TB_CATEGORY ||--o{ TB_PRODUCT : "agrupa"
    TB_SALE ||--|{ TB_SALE_ITEM : "contém"
    TB_PRODUCT ||--o{ TB_SALE_ITEM : "vendido em"
```

### Versão 2 (depois que a venda funcionar)

```mermaid
erDiagram
    TB_PRODUCT ||--o{ TB_PRODUCT_BATCH : "possui lotes"
    TB_PRODUCT ||--o{ TB_STOCK_MOVEMENT : "movimenta"
    TB_USER ||--o{ TB_STOCK_MOVEMENT : "executa"
    TB_PRODUCT_BATCH ||--o{ TB_SALE_ITEM : "baixa de"

    TB_PRODUCT_BATCH {
        uuid id PK
        uuid product_id FK
        string batch_number
        int quantity
        date expiration_date
        datetime created_at
    }

    TB_STOCK_MOVEMENT {
        uuid id PK
        uuid product_id FK
        uuid user_id FK
        string type "IN | SALE | LOSS | ADJUSTMENT"
        int quantity
        string reason
        datetime created_at
    }
```

Na versão 2, `stock_quantity` do produto vira a soma dos lotes, e `tb_sale_item` ganha um `batch_id` opcional. Cole os blocos no README para manter um único modelo oficial.

## Dicionário de dados e regras

Cada regra vale nos dois lados: Bean Validation no Spring e `Validators` no Angular. O front valida para dar feedback rápido; o backend valida porque é o único lado confiável.

| Entidade | Campo | Tipo Java | TypeScript | Regra |
| --- | --- | --- | --- | --- |
| Product | name | String | string | Obrigatório, 2 a 40 caracteres, único |
| Product | barcode | String | string | Opcional, só dígitos (8 ou 13 para EAN), único |
| Product | price | BigDecimal | number | Obrigatório, maior que 0 |
| Product | stockQuantity | Integer | number | Obrigatório, maior ou igual a 0 |
| Product | minStock | Integer | number | Opcional, padrão 0, maior ou igual a 0 |
| Product | categoryId | UUID | string | Obrigatório, precisa existir e estar ativa |
| Product | active | boolean | boolean | Padrão true; inativo não aparece no PDV |
| Category | name | String | string | Obrigatório, até 40 caracteres, único (ignorando maiúsculas) |
| Category | description | String | string | Opcional, até 255 caracteres |
| User | email | String | string | Obrigatório, formato de e-mail, único |
| User | passwordHash | String | (nunca vai ao front) | BCrypt; a senha pura nunca é gravada nem devolvida |
| User | role | enum Role | 'ADMIN' \| 'OPERATOR' | Obrigatório |
| Sale | totalAmount | BigDecimal | number | Calculado no backend pela soma dos subtotais, nunca enviado pelo front |
| Sale | user | User | (do token) | Vem do usuário logado, nunca do corpo da requisição |
| SaleItem | quantity | Integer | number | Maior que 0 e no máximo o estoque disponível |
| SaleItem | unitPrice | BigDecimal | number | Copiado do produto no momento da venda |

As duas últimas regras de venda são de segurança: valor total e operador enviados pelo cliente podem ser falsificados.

## Passo a passo

Sete fases, cada uma termina com algo funcionando de ponta a ponta. Marque as tarefas conforme avança e leia a documentação da fase depois de aplicar, para comparar com o que você fez.

### Fase 1: Produtos (hoje)

Backend, só o mínimo para o front funcionar:

- [ ] Trocar `Category` por `categoryId` no `ProductForm` e por um DTO resumido de categoria no `ProductDetail`
- [ ] Adicionar `@Valid` no PUT e mensagens nas anotações de validação
- [ ] Criar a listagem paginada (`GET /products`) e a inativação
- [ ] Configurar CORS para `http://localhost:4200`
- [ ] Devolver erros com o nome do campo e chaves em camelCase

Frontend:

- [ ] Rota padrão com `redirectTo` e menu com `routerLink`
- [ ] Interfaces `ProductForm`, `ProductDetail` e `Category`
- [ ] Formulário reativo com validações, usando categorias mockadas
- [ ] `ProductService` com `HttpClient` e `provideHttpClient()`
- [ ] Ligar o formulário à API e tratar erro 422 no campo certo
- [ ] Tela de listagem e edição reaproveitando o formulário
- [ ] Cards do topo calculados com `computed()`

Leia depois:

- [Angular: Reactive Forms](https://angular.dev/guide/forms/reactive-forms) e [Form Validation](https://angular.dev/guide/forms/form-validation)
- [Angular: HTTP Client](https://angular.dev/guide/http) e [Signals](https://angular.dev/guide/signals)
- [Angular: Routing](https://angular.dev/guide/routing) e [CurrencyPipe](https://angular.dev/api/common/CurrencyPipe)
- [MDN: CORS](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) e [Spring: CORS](https://docs.spring.io/spring-framework/reference/web/webmvc-cors.html)
- [Spring: Bean Validation](https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html)
- [Spring Data JPA: referência](https://docs.spring.io/spring-data/jpa/reference/) (seção de paging and sorting)
- Tutorial guiado: [Angular — First App](https://angular.dev/tutorials/first-app)

### Fase 2: Categorias

- [ ] CRUD de categoria no backend (`CategoryService`, `CategoryValidator` e controller, que hoje estão vazios)
- [ ] Tela de categorias no Angular e o select do produto vindo da API em vez do mock
- [ ] Impedir inativar categoria que tem produtos ativos

Leia depois:

- [MapStruct: guia de referência](https://mapstruct.org/documentation/stable/reference/html/)
- [RxJS: overview](https://rxjs.dev/guide/overview) (operadores `switchMap`, `catchError`, `finalize`)

### Fase 3: Qualidade do backend

- [ ] Injeção por construtor no lugar de `@Autowired` em campo
- [ ] `@Transactional` do Spring nos services que gravam
- [ ] Revisar `cascade` em `Category.products`
- [ ] Perfis `dev` e `prod` (H2 só em dev)
- [ ] Trocar o formato de erro por `ProblemDetail`
- [ ] Testes de service (JUnit + Mockito) e de controller (MockMvc)

Leia depois:

- [Baeldung: Constructor Injection](https://www.baeldung.com/constructor-injection-in-spring) e [JPA Cascade Types](https://www.baeldung.com/jpa-cascade-types)
- [Spring: transações declarativas](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative.html)
- [Spring Boot: Profiles](https://docs.spring.io/spring-boot/reference/features/profiles.html)
- [Spring: Error Responses / ProblemDetail](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html)
- [Spring Guide: Testing the Web Layer](https://spring.io/guides/gs/testing-web)

### Fase 4: Usuários e segurança

- [ ] Entidade `User` com senha em BCrypt e enum `Role`
- [ ] Spring Security com login que devolve JWT
- [ ] Regras por perfil: ADMIN gerencia cadastros, OPERATOR só consulta e vende
- [ ] Tela de login no Angular, interceptor que envia o token e guards nas rotas
- [ ] Nome do usuário logado no topo (hoje fixo como "Olá, usuário")

Leia depois:

- [Spring Security: referência](https://docs.spring.io/spring-security/reference/index.html) e [Password Storage](https://docs.spring.io/spring-security/reference/features/authentication/password-storage.html)
- [Spring Security: JWT Resource Server](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html)
- [Angular: Interceptors](https://angular.dev/guide/http/interceptors)
- [OWASP Top 10](https://owasp.org/www-project-top-ten/)

### Fase 5: Venda (frente de caixa)

- [ ] Endpoint de venda transacional: valida estoque, congela preço, calcula total e dá baixa
- [ ] Cancelamento que devolve o estoque
- [ ] Tela de PDV: busca por código de barras, carrinho com signals, forma de pagamento e finalização

Leia depois:

- [Baeldung: Optimistic Locking in JPA](https://www.baeldung.com/jpa-optimistic-locking) (duas vendas do último pão ao mesmo tempo)
- [Angular: Signals](https://angular.dev/guide/signals) (`computed` para total do carrinho)

### Fase 6: Infra e entrega

A fase mais próxima do seu foco em cloud, infra e segurança.

- [ ] Migrations com Flyway no lugar de `ddl-auto: update`
- [ ] PostgreSQL via Docker Compose
- [ ] Dockerfile multi-stage do backend e build do Angular servido por Nginx
- [ ] Pipeline no GitHub Actions: build, testes e análise de dependências
- [ ] Deploy na AWS: front em S3 + CloudFront, API em container, banco no RDS, segredos fora do código

Leia depois:

- [Spring Boot: Database Initialization (Flyway)](https://docs.spring.io/spring-boot/how-to/data-initialization.html)
- [Docker: Get Started](https://docs.docker.com/get-started/) e [Spring Boot with Docker](https://spring.io/guides/topicals/spring-boot-docker)
- [GitHub Actions: documentação](https://docs.github.com/en/actions)
- [AWS: site estático no S3](https://docs.aws.amazon.com/AmazonS3/latest/userguide/WebsiteHosting.html)

### Fase 7: Lotes e movimentação de estoque

- [ ] Tabelas `tb_product_batch` e `tb_stock_movement` (versão 2 do diagrama)
- [ ] Baixa por lote (FEFO) na venda e registro de perdas
- [ ] Relatórios: vendas por dia, por operador e produtos perto do vencimento
