
# 🥟 Baozi Store — API REST

## 📌 Sobre o projeto

A **Baozi Store** é um projeto acadêmico desenvolvido para a disciplina de Desenvolvimento Web Back-End. O projeto consiste na criação de uma API REST para gerenciamento de uma loja fictícia, permitindo o controle de clientes, produtos e pedidos.

A aplicação foi desenvolvida utilizando Java e Spring Boot, com integração ao banco de dados MySQL para armazenamento e gerenciamento das informações.

O objetivo principal é aplicar conceitos de desenvolvimento Back-End, arquitetura REST, operações CRUD, integração com banco de dados e validação de dados.

## 🚀 Funcionalidades

- Cadastro de clientes.
- Consulta e listagem de clientes.
- Cadastro de produtos.
- Consulta e listagem de produtos.
- Criação de pedidos.
- Consulta e listagem de pedidos.
- Exclusão de pedidos.
- Validação da existência de clientes e produtos antes de registrar um pedido.

## 🛠️ Tecnologias utilizadas

- **Java** — Linguagem de programação.
- **Spring Boot** — Framework para desenvolvimento da API.
- **Spring Web** — Criação dos endpoints REST.
- **Spring Data JPA** — Persistência e gerenciamento de dados.
- **MySQL** — Banco de dados relacional.
- **Maven** — Gerenciamento de dependências.
- **Postman** — Testes das requisições HTTP.
- **Lombok** — Redução de código repetitivo.

## 📂 Estrutura do projeto

```text
baozi-store/
├── src/
│   └── main/
│       ├── java/
│       │   └── baozi_store/
│       │       ├── Controller/
│       │       ├── model/
│       │       ├── Repository/
│       │       └── BaoziStoreApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## ⚙️ Como executar o projeto

### 1. Pré-requisitos

- Java JDK instalado.
- MySQL instalado e em execução.
- IntelliJ IDEA ou outra IDE Java.
- Maven.

### 2. Configuração do banco de dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE baozi_store;
```

### 3. Configuração da conexão

Configure o arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/baozi_store
spring.datasource.username=root
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Substitua `SUA_SENHA` pela senha do seu MySQL.

### 4. Executar a aplicação

Abra o projeto na IDE e execute a classe:

`BaoziStoreApplication.java`

A API estará disponível em:

http://localhost:8080

## 🔗 Endpoints principais

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| POST | /pedidos | Criar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Buscar pedido |
| DELETE | /pedidos/{id} | Excluir pedido |

## 🧪 Testes

Os endpoints da API podem ser testados utilizando o Postman, realizando requisições HTTP dos tipos GET, POST e DELETE.

## 🎓 Objetivo acadêmico

Este projeto tem como finalidade desenvolver conhecimentos práticos em programação Back-End, construção de APIs REST, integração com bancos de dados relacionais e utilização de ferramentas comuns no desenvolvimento de software.

---

**Baozi Store** — Projeto acadêmico de Desenvolvimento Web Back-End.
