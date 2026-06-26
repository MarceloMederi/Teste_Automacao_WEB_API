# Automação API

## Descrição

Projeto desenvolvido como desafio técnico utilizando **Java**,
**Maven**, **Rest Assured**, **Cucumber** e **JUnit 5**.

A automação contempla:

-   Consulta de produto por ID (GET);
-   Criação de produto (POST);
-   Validação do Status Code;
-   Validação dos campos `id`, `title` e `price`;
-   Cenário de validação de campos obrigatórios.

> **Observação:** A API DummyJSON é uma API pública de demonstração e
> aceita payloads incompletos no endpoint de criação. Por isso, o
> cenário de campos obrigatórios valida a resposta da API de acordo com
> o comportamento desse serviço.

------------------------------------------------------------------------

## Tecnologias

-   Java 21
-   Maven
-   Rest Assured
-   Cucumber
-   JUnit 5
-   Jackson

------------------------------------------------------------------------

## Estrutura do Projeto

``` text
src
├── main
│   └── java
└── test
    ├── java
    │   ├── runners
    │   ├── steps
    │   └── utils
    └── resources
        └── features
            └── produto.feature
```

------------------------------------------------------------------------

## API utilizada

Base URL:

`https://dummyjson.com/products`

Endpoints:

-   GET `/products/1`
-   POST `/products/add`

------------------------------------------------------------------------

## Como executar

1.  Abrir o projeto no IntelliJ IDEA.
2.  Atualizar as dependências do Maven.
3.  Executar a classe `ProdutoRunnerTest.java`.

------------------------------------------------------------------------

## Evidências

As evidências ficam na pasta:

``` text
evidencias_api/
```

Arquivos:

-   evidencia_execucao.png
-   log_execucao.txt

------------------------------------------------------------------------

## Autor

Marcelo Medeiros
