# Controle de gastos

API para anotar os gastos do dia a dia, separar por categoria e ver o total do mês.

Feita com Java 21, Spring Boot e PostgreSQL.

## Como rodar

Precisa ter o Java 21 e o PostgreSQL instalados.

Primeiro crie o banco:

```sql
create database gastos;
```

O projeto usa o usuário `postgres` com a senha `postgres`. Se a sua for outra, coloque nas variáveis `DB_USER` e `DB_PASSWORD`.

Depois é só rodar (a tabela é criada sozinha):

```
.\mvnw.cmd spring-boot:run
```

A API abre em `http://localhost:8080`.

## Rotas

- `GET /gastos` lista os gastos
- `GET /gastos?categoria=LAZER` lista só os gastos de uma categoria
- `GET /gastos/total?mes=2026-12` mostra o total do mês
- `GET /gastos/{id}` busca um gasto
- `POST /gastos` cadastra um gasto
- `PUT /gastos/{id}` edita um gasto
- `DELETE /gastos/{id}` apaga um gasto

Se o id não existir, a API responde 404.

Exemplo para cadastrar ou editar:

```json
{
  "descricao": "Mercado",
  "valor": 85.90,
  "data": "2026-12-29",
  "categoria": "ALIMENTACAO"
}
```

Categorias: `ALIMENTACAO`, `TRANSPORTE`, `MORADIA`, `SAUDE`, `LAZER` e `OUTROS`.
