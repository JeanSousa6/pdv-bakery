Aqui está um modelo de **Entidade-Relacionamento (ER)** estruturado para um sistema de PDV (Ponto de Venda) simples, contemplando o controle de usuários com perfis distintos (**ADMIN** e **Operador**) e o registro de vendas.

---

## 1. Definição das Entidades e Atributos

### **Usuário (User)**

Responsável pelo controle de acesso ao sistema (Admin e Operador).

* **id** (PK - Chave Primária)
* **nome** (String)
* **email** (String, Único)
* **senha** (String, Hash criptografado)
* **tipo** (Enum: `ADMIN`, `OPERADOR`)
* **criado_em** (Timestamp)

### **Categoria (Category)**

Agrupa os produtos para organização do estoque.

* **id** (PK)
* **nome** (String)
* **descricao** (String, Opcional)

### **Produto (Product)**

Itens disponíveis para comercialização no PDV.

* **id** (PK)
* **codigo_barras** (String, Único)
* **nome** (String)
* **preco_venda** (Decimal)
* **estoque_atual** (Inteiro)
* **categoria_id** (FK - Chave Estrangeira ligada a *Categoria*)

### **Venda (Sale)**

Representa a transação de fechamento de caixa (o "serviço de registro" da venda).

* **id** (PK)
* **data_hora** (Timestamp)
* **valor_total** (Decimal)
* **forma_pagamento** (Enum: `DINHEIRO`, `CARTAO_CREDITO`, `CARTAO_DEBITO`, `PIX`)
* **usuario_id** (FK - Ligado a *Usuário* — registra qual operador ou admin realizou a venda)

### **Item_Venda (Sale_Item)**

Detalha quais produtos e quantidades foram vendidos em cada transação (relação N:M entre Venda e Produto).

* **id** (PK)
* **venda_id** (FK - Ligado a *Venda*)
* **produto_id** (FK - Ligado a *Produto*)
* **quantidade** (Inteiro)
* **preco_unitario** (Decimal - armazena o preço no momento da venda)
* **subtotal** (Decimal - `quantidade * preco_unitario`)

---

## 2. Diagrama Entidade-Relacionamento (Visual)

```mermaid
erDiagram
    USUARIO {
        int id PK
        string nome
        string email
        string senha
        string tipo "ADMIN ou OPERADOR"
        datetime criado_em
    }

    CATEGORIA {
        int id PK
        string nome
        string descricao
    }

    PRODUTO {
        int id PK
        string codigo_barras
        string nome
        decimal preco_venda
        int estoque_atual
        int categoria_id FK
    }

    VENDA {
        int id PK
        datetime data_hora
        decimal valor_total
        string forma_pagamento
        int usuario_id FK
    }

    ITEM_VENDA {
        int id PK
        int venda_id FK
        int produto_id FK
        int quantidade
        decimal preco_unitario
        decimal subtotal
    }

    USUARIO ||--o{ VENDA : "realiza"
    CATEGORIA ||--o{ PRODUTO : "contém"
    VENDA ||--|{ ITEM_VENDA : "possui"
    PRODUTO ||--o{ ITEM_VENDA : "incluído_em"

```

---

## 3. Regras de Relacionamento e Cardinalidade

* **Usuário para Venda ($1:N$)**: Um **Usuário** (Operador ou Admin) pode realizar *várias* vendas ao longo do dia, mas cada **Venda** é associada a apenas *um* usuário responsável pelo registro.
* **Categoria para Produto ($1:N$)**: Uma **Categoria** pode possuir *muitos* produtos, mas cada **Produto** pertence obrigatoriamente a *uma* única categoria.
* **Venda para Item_Venda ($1:N$)**: Uma **Venda** é composta por *um ou mais* itens de venda.
* **Produto para Item_Venda ($1:N$)**: Um **Produto** pode aparecer em *vários* itens de vendas diferentes ao longo do tempo.

---

## 4. Regras de Negócio Básicas para os Perfis

1. **ADMIN**:
* Possui acesso total ao sistema.
* Pode cadastrar, editar e excluir produtos e categorias.
* Pode gerenciar usuários (criar novos operadores, alterar senhas).
* Pode visualizar relatórios de vendas e fechar o caixa geral.


2. **OPERADOR**:
* Acesso restrito à tela de PDV (frente de caixa).
* Pode consultar preços de produtos e realizar o **serviço de registro de vendas**.
* Não pode alterar preços ou gerenciar o cadastro de itens/usuários.


```mermaid
erDiagram

USUARIO {
    int id PK
    string nome
    string email
    string senha
    string tipo "ADMIN ou OPERADOR"
    datetime criado_em
}

CATEGORIA {
    int id PK
    string nome
    string descricao
}

PRODUTO {
    int id PK
    string codigo_barras
    string nome
    decimal preco_venda
    int categoria_id FK
}

LOTE_PRODUTO {
    int id PK
    int produto_id FK
    string numero_lote
    int quantidade_atual
    date data_vencimento
}

VENDA {
    int id PK
    datetime data_hora
    decimal valor_total
    string forma_pagamento
    int usuario_id FK
}

ITEM_VENDA {
    int id PK
    int venda_id FK
    int produto_id FK
    int lote_id FK
    int quantidade
    decimal preco_unitario
    decimal subtotal
}

%% Relacionamentos e Cardinalidades
USUARIO ||--o{ VENDA : "realiza (1 para muitos)"
CATEGORIA ||--o{ PRODUTO : "contém (1 para muitos)"
PRODUTO ||--|{ LOTE_PRODUTO : "possui lotes (1 para muitos obrigatório)"
VENDA ||--|{ ITEM_VENDA : "possui itens (1 para muitos obrigatório)"
PRODUTO ||--o{ ITEM_VENDA : "incluído em (1 para muitos)"
LOTE_PRODUTO ||--o{ ITEM_VENDA : "fornece do lote (1 para muitos)"

```


