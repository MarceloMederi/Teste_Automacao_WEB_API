Feature: Compra de produto

  Scenario: Validar valor do produto na sacola

    Given que acesso o site da Petz

    When pesquiso pelo produto "Escada Baw & Miaw Grafite para Cães e Gatos"

    And adiciono o produto na sacola

    Then o valor da sacola deve ser igual ao valor do produto