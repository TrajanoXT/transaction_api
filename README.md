# Transaction Statistics API

API REST para registrar transações em memória e calcular estatísticas dentro de uma janela de tempo configurável.

O projeto foi desenvolvido como exercício de processamento temporal: somente transações posteriores ao início do intervalo solicitado participam do cálculo.

## Tecnologias

- Java 21
- Spring Boot 4.0
- Spring Web MVC
- SpringDoc OpenAPI
- Spring Boot Actuator
- Lombok
- Maven

## Regras implementadas

- Rejeição de transações com valor negativo
- Rejeição de transações com data futura
- Armazenamento em memória
- Exclusão de todas as transações
- Janela estatística configurável em segundos
- Cálculo de quantidade, soma, média, mínimo e máximo
- Resposta zerada quando não há transações no intervalo

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/transaction` | Registra uma transação |
| `DELETE` | `/transaction` | Remove todas as transações |
| `GET` | `/statistic` | Retorna as estatísticas dos últimos 60 segundos |
| `GET` | `/statistic?intervalSearch=120` | Usa uma janela personalizada em segundos |

Exemplo de requisição:

```json
{
  "valor": 125.50,
  "dateTime": "2026-08-28T14:30:00-03:00"
}
```

## Execução

```bash
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Documentação e monitoramento

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- Actuator: `http://localhost:8080/actuator`

## Testes

```bash
./mvnw test
```

## Status

Projeto em desenvolvimento. Os próximos passos são adicionar testes unitários, tornar o armazenamento seguro para acesso concorrente, usar uma abstração de relógio nos testes e representar valores monetários com `BigDecimal`.
