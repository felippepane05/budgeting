# Budgeting

Projeto do desafio de Spring AI da DIO. Registra e consulta gastos por categoria, com comandos de voz e resposta em áudio.

Base: [dio-spring-boot-learning-track](https://github.com/digitalinnovationone/dio-spring-boot-learning-track/tree/main/05-spring-ai).

## O que foi alterado

Validação para impedir gastos com valor zero ou negativo, com três testes: valor zero, negativo e positivo.

## Como rodar

Usa Java 25, Spring Boot, Spring AI, Gradle e MySQL. Para a parte de voz, é preciso uma chave da OpenAI com créditos.

Com o MySQL iniciado, crie o banco `transaction` e configure as variáveis abaixo no IntelliJ. Ajuste usuário, senha e porta conforme seu banco:

```text
OPENAI_API_KEY=sua_chave
SPRING_DOCKER_COMPOSE_ENABLED=false
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3307/transaction
SPRING_DATASOURCE_USERNAME=app
SPRING_DATASOURCE_PASSWORD=app
```

No terminal do projeto:

```powershell
.\gradlew.bat bootRun
```

## Como usar

Envie um áudio para `POST http://localhost:8080/transactions/ai`, usando `multipart/form-data` e o campo `file`. Exemplo de fala: “Gastei vinte reais no mercado”. A API devolve a resposta em MP3.

Para cadastrar sem áudio, use `POST /transactions`:

```json
{
  "description": "Mercado",
  "category": "GROCERIES",
  "amount": 2000
}
```

`amount` é informado em centavos. Categorias: `GROCERIES`, `PHARMA` e `AUTO`.

Para listar os gastos de mercado: `GET /transactions/GROCERIES`.

## Testes da validação

```powershell
.\gradlew.bat test --tests dio.budgeting.application.PersistTransactionUseCaseTest
```

Esse comando não usa a OpenAI. Os testes de integração de IA usam créditos.

