Feature: API Produtos

  Scenario: Consultar um produto por ID
    Given que informo o id do produto 1
    When envio uma requisicao GET
    Then o status code deve ser 200
    And o nome do produto deve ser preenchido
    And o preco deve ser maior que zero

  Scenario: Criar um produto
    Given que possuo um novo produto
    When envio uma requisicao POST
    Then o status code da criacao deve ser 201
    And o id do produto criado deve ser preenchido
    And o titulo do produto criado deve ser "Notebook Gamer"

  Scenario: Validar campos obrigatorios
    Given que envio um produto sem titulo
    When envio uma requisicao POST
    Then valido a resposta da API para campos obrigatorios