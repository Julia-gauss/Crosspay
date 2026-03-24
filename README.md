# CrossPay

API REST feita em Java com Spring Boot para simular transferências internacionais entre contas com moedas diferentes. A ideia é reproduzir, de forma simples, como funcionam conversões de moeda e aplicação de taxas em uma fintech.

## Sobre o projeto

Esse projeto foi desenvolvido para praticar backend com um cenário mais próximo do mundo real. Em vez de só CRUD básico, ele simula uma transferência internacional, incluindo:

• conversão de moeda em tempo real;
• cobrança de taxa de serviço;
• aplicação de IOF;
• atualização de saldo entre contas.

Também foi uma forma de trabalhar melhor a organização do código e a separação de responsabilidades.

## O que dá pra fazer

• criar usuários;
• criar contas em diferentes moedas;
• listar usuários e contas;
• fazer transferências entre contas;
• calcular automaticamente taxas e conversão;
• realizar login simples por email.

## Tecnologias usadas

• Java 17
• Spring Boot
• Spring Web
• Spring Data JPA
• Bean Validation
• H2 Database
• Maven
• Swagger (OpenAPI)
• ExchangeRate API (para câmbio real)

## Estrutura

O projeto está organizado em camadas:

• controller → onde ficam os endpoints;
• service → regras de negócio;
• repository → acesso ao banco;
• model → entidades;
• dto → dados de entrada e saída;
• config → configurações.

## Como rodar o projeto

1. Clone o repositório
2. Abra no VS Code
3. Configure a variável de ambiente com sua chave da API de câmbio:

```bash
EXCHANGERATE_API_KEY=sua_chave_aqui
```

4. Execute a aplicação
5. Acesse o Swagger

## Endereço da aplicação

```text
http://localhost:8081
```

## Documentação (Swagger)

```text
http://localhost:8081/swagger-ui.html
```

## Exemplo de uso

### Criar usuário

```json
{
  "name": "Julia",
  "email": "julia@email.com"
}
```

### Criar conta

```json
{
  "userId": 1,
  "currency": "BRL",
  "balance": 1000
}
```

### Fazer transferência

```json
{
  "sourceAccountId": 1,
  "targetAccountId": 2,
  "amount": 500
}
```

### Resposta

```json
{
  "amountSent": 500.00,
  "exchangeRate": 0.190200,
  "serviceFee": 10.00,
  "iof": 5.50,
  "amountReceived": 92.15,
  "sourceCurrency": "BRL",
  "targetCurrency": "USD"
}
```

## Observações

• O banco é em memória (H2), então os dados são perdidos ao reiniciar a aplicação;
• A taxa de câmbio vem de uma API externa, então pode variar;
• A chave da API não deve ser commitada no repositório.

## Melhorias futuras

• autenticação com JWT;
• persistência em banco real (PostgreSQL);
• testes automatizados;
• controle de acesso por usuário.

## Autora

Júlia Gauss Corrêa

