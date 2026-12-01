# API REST – Baozi Store

Trabalho de Desenvolvimento Web Back-End.
API REST em Java com Spring Boot, Spring Data JPA e MySQL, seguindo o padrão MVC do Spring.

## Estrutura
- `model`: entidades Cliente, Produto e Pedido
- `repository`: interfaces que estendem JpaRepository
- `controller`: controllers REST (@RestController)

## Endpoints
| Método | URL | Ação |
|---|---|---|
| POST | /clientes | criar |
| GET | /clientes | listar todos |
| GET | /clientes/{id} | consultar por ID |
| PUT | /clientes/{id} | atualizar |
| DELETE | /clientes/{id} | apagar |

Os mesmos endpoints existem para `/produtos` e `/pedidos`.

## Como rodar
1. Ajuste o usuário e a senha do MySQL em `src/main/resources/application.properties`.
2. Rode `BaozistoreApplication` (Run As > Java Application).
3. O banco `bd_baozistore` é criado automaticamente.
