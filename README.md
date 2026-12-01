
# Sales Store - API REST

## Sobre o projeto

A Sales Store é uma API REST desenvolvida para uma loja fictícia de doces, com o objetivo de gerenciar clientes, produtos e pedidos.

O projeto foi desenvolvido para fins acadêmicos, aplicando conceitos de programação orientada a objetos, desenvolvimento de APIs REST, persistência de dados e integração com banco de dados relacional.

## Objetivo

Desenvolver uma aplicação backend capaz de realizar operações de cadastro, consulta, atualização e exclusão de registros, utilizando a arquitetura MVC e os princípios de uma API REST.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Visual Studio Code
- Git e GitHub

## Funcionalidades

### Clientes

- Cadastrar clientes
- Listar todos os clientes
- Consultar cliente por ID
- Atualizar dados do cliente
- Excluir clientes

### Produtos

- Cadastrar produtos
- Listar todos os produtos
- Consultar produto por ID
- Atualizar informações do produto
- Excluir produtos

### Pedidos

- Cadastrar pedidos
- Relacionar clientes e produtos
- Listar todos os pedidos
- Consultar pedido por ID
- Atualizar pedidos
- Excluir pedidos

## Endpoints da API

### Clientes

| Método | Endpoint | Descrição |
| --- | --- | --- |
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| PUT | /clientes/{id} | Atualizar cliente |
| DELETE | /clientes/{id} | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
| --- | --- | --- |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| PUT | /produtos/{id} | Atualizar produto |
| DELETE | /produtos/{id} | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
| --- | --- | --- |
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| PUT | /pedidos/{id} | Atualizar pedido |
| DELETE | /pedidos/{id} | Excluir pedido |

## Estrutura do projeto

- model: entidades e relacionamentos.
- repository: acesso e persistência dos dados.
- controller: gerenciamento das requisições HTTP.
- resources: configurações da aplicação.

## Como executar o projeto

### Pré-requisitos

- Java JDK 21
- MySQL Server
- Git
- Postman (opcional, para testes)

### Banco de dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE IF NOT EXISTS sales_store;
```

### Configuração da senha

No terminal PowerShell, configure a variável de ambiente:

```powershell
$env:MYSQL_PASSWORD = Read-Host "Digite a senha do MySQL" -MaskInput
```

A senha do banco de dados não está armazenada diretamente no código-fonte.

A configuração padrão utiliza o usuário root do MySQL e a porta 3306.

### Executar a aplicação

Na pasta raiz do projeto, utilizando o mesmo terminal PowerShell, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível em:

http://localhost:8080

## Testes

Os testes da API foram realizados utilizando o Postman, contemplando as quatro operações do CRUD:

- Create (POST)
- Read (GET)
- Update (PUT)
- Delete (DELETE)

## Autora

Aline Sales

Graduanda em Análise e Desenvolvimento de Sistemas.

Projeto desenvolvido para fins acadêmicos.
