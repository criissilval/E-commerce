# E-Commerce API

API REST para um sistema de E-Commerce desenvolvida com Spring Boot.

## 🚀 Sobre o Projeto

Este projeto é uma API RESTful que fornece funcionalidades básicas de um sistema de e-commerce, incluindo o gerenciamento de clientes, produtos e pedidos.

## 🛠️ Tecnologias Utilizadas

- **Java 21**: Versão da linguagem Java utilizada.
- **Spring Boot 3.2.5**: Framework principal para a construção da aplicação.
- **Spring Data JPA**: Para persistência de dados.
- **Hibernate**: Implementação da especificação JPA.
- **PostgreSQL**: Banco de dados relacional utilizado.
- **Maven**: Gerenciador de dependências e build do projeto.

---


## Endpoints da API

A API fornece endpoints para gerenciar Clientes, Produtos e Pedidos.

### Exemplo: Endpoints de Cliente (`/clientes`)

| Método | Rota                | Descrição                               | Exemplo de Corpo (Body)                                |
| :----- | :------------------ | :---------------------------------------- | :----------------------------------------------------- |
| `POST` | `/clientes`         | Cria um novo cliente.                     | `{ "nome": "Carlos", "email": "carlos@email.com" }`    |
| `GET`  | `/clientes`         | Lista todos os clientes.                  | N/A                                                    |
| `GET`  | `/clientes/{id}`    | Busca um cliente específico pelo seu ID.  | N/A                                                    |
| `PUT`  | `/clientes/{id}`    | Atualiza todos os dados de um cliente.    | `{ "nome": "Carlos Souza", "email": "carlos@email.com" }` |
| `DELETE`| `/clientes/{id}`    | Deleta um cliente.                        | N/A                                                    |

Endpoints similares existem para `/produtos` e `/pedidos`.

### Exemplo de uso com Postman

1.  **Criar um Cliente**:
    - **Método**: `POST`
    - **URL**: `http://localhost:8082/clientes`
    - **Body**: `raw`, `JSON`
    - **Conteúdo**:
      ```json
      {
          "nome": "Ana Silva",
          "email": "ana.silva@email.com",
          "cpf": "123.456.789-00"
      }
      ```

2.  **Listar Clientes**:
    - **Método**: `GET`
    - **URL**: `http://localhost:8082/clientes`

