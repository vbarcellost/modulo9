# Exercício Módulo 9 - Abrigo de Animais

Projeto Spring Boot para o exercício do módulo 9.

## O que foi implementado

- O modelo de dados agora aceita cachorros e gatos resgatados pelo abrigo.
- As APIs permitem cadastrar e listar cachorros.
- As APIs permitem cadastrar e listar gatos.
- Foi criada a API que retorna quantos animais cada funcionário resgatou dentro de um intervalo de datas.
- O intervalo máximo permitido para a consulta de resgates é de um ano.

## Endpoints

### Funcionários

```http
POST /funcionarios
GET /funcionarios
```

Exemplo de cadastro:

```json
{
  "nome": "Ana Souza",
  "email": "ana@abrigo.com"
}
```

### Cachorros

```http
POST /animais/cachorros
GET /animais/cachorros
```

Exemplo de cadastro:

```json
{
  "nome": "Thor",
  "raca": "Vira-lata",
  "idade": 3,
  "dataResgate": "2026-07-01",
  "funcionarioId": 1,
  "porte": "medio"
}
```

### Gatos

```http
POST /animais/gatos
GET /animais/gatos
```

Exemplo de cadastro:

```json
{
  "nome": "Mingau",
  "raca": "Siamese",
  "idade": 2,
  "dataResgate": "2026-07-01",
  "funcionarioId": 1,
  "fivFelvNegativo": true
}
```

### Resgates por funcionário

```http
GET /animais/resgates-por-funcionario?dataInicio=2026-01-01&dataFim=2026-07-01
```

Resposta:

```json
[
  {
    "funcionarioId": 1,
    "funcionarioNome": "Ana Souza",
    "quantidadeAnimais": 2
  }
]
```

## Como executar

```bash
mvn spring-boot:run
```

Aplicação: `http://localhost:8080`

Console H2: `http://localhost:8080/h2-console`

## Como testar

```bash
mvn test
```
