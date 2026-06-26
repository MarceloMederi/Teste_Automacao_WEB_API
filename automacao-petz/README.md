# Automação Web - Petz

## Descrição

Projeto desenvolvido como desafio técnico utilizando Java, Selenium WebDriver, Cucumber e JUnit 5.

A automação realiza o fluxo básico solicitado no desafio:

- Acessa o site da Petz;
- Pesquisa o produto **Escada Baw & Miaw Grafite para Cães e Gatos**;
- Captura o preço do produto;
- Adiciona o produto na sacola;
- Captura o valor do subtotal da sacola;
- Valida que o valor do produto é igual ao valor da sacola.

---

## Tecnologias

- Java 11
- Maven
- Selenium WebDriver
- Cucumber
- JUnit 5

---

## Estrutura do Projeto

```
src
├── main
│   └── java
│
└── test
    ├── java
    │   ├── pages
    │   ├── runners
    │   ├── steps
    │   └── utils
    │
    └── resources
        └── features
            └── produto.feature
```

---

## Como executar

1. Clone o projeto.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o Maven baixar as dependências.
4. Execute a classe:

```
ProdutoRunnerTest.java
```

ou execute o arquivo:

```
produto.feature
```

---

## Fluxo automatizado

- Acessa o site da Petz;
- Pesquisa o produto;
- Captura o preço do produto;
- Adiciona o produto na sacola;
- Captura o subtotal da sacola;
- Valida que os valores são iguais.

---

## Exemplo do Log

```
Entrou na HomePage
Produto pesquisado: Escada Baw & Miaw Grafite para Cães e Gatos
Preço capturado: R$ 299,99
Clique na sacola executado
Produto adicionado
Fazendo validação do valor produto -> valor sacola
Valor Produto: R$ 299,99
Valor Sacola: R$ 299,99
VALIDAÇÃO OK
```

---

## Evidências

As evidências da execução encontram-se na pasta:

```
evidencias_manual/
```

Arquivos:

- Evidencia_1.png
- Evidencia_2.png
- Evidencia_3.png
- log_execucao.txt

---

## Autor

Marcelo Medeiros