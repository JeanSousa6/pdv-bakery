# 🛒 PDV Simples - Sistema de Ponto de Venda

![License](https://img.shields.io/badge/license-MIT-blue.svg)
![Status](https://img.shields.io/badge/status-Em%20Desenvolvimento-yellow.svg)

Um sistema simples de **Ponto de Venda (PDV)** desenvolvido para gerenciamento de vendas, controle de estoque básico e autenticação de usuários com diferentes níveis de permissão (**ADMIN** e **OPERADOR**).

---

## 📌 Sumário

- [Visão Geral](#-visão-geral)
- [Funcionalidades](#-funcionalidades)
- [Perfis de Acesso](#-perfis-de-acesso)
- [Modelo de Dados (ER)](#-modelo-de-dados-er)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Como Executar o Projeto](#-como-executar-o-projeto)
- [Licença](#-licença)

---

## 🚀 Visão Geral

O objetivo deste projeto é disponibilizar um serviço ágil de registro de vendas para frente de caixa, integrando a movimentação de estoque com relatórios e controle de acesso seguro.

---

## ✨ Funcionalidades

- 🔑 **Autenticação & Autorização**: Login seguro com controle de perfil via JWT/Sessão.
- 📦 **Gestão de Produtos e Categorias**: Cadastro, edição, listagem e controle de estoque.
- 💳 **Registro de Vendas (PDV)**: Lançamento de itens por código de barras ou busca manual, cálculo automático e diferentes formas de pagamento (Dinheiro, Cartão, Pix).
- 📊 **Histórico e Relatórios**: Registro detalhado de qual operador realizou cada transação.

---

## 👤 Perfis de Acesso

| Perfil | Permissões |
| :--- | :--- |
| **ADMIN** | Acesso total: Gestão de usuários, produtos, categorias, alteração de preços e visualização de relatórios financeiros. |
| **OPERADOR** | Acesso restrito: Consulta de produtos e realização/registro de vendas na frente de caixa. |

---

## 🗄️ Modelo de Dados (ER)

O modelo relacional do banco de dados foi projetado da seguinte forma:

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
