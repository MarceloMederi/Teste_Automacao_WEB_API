package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;
import pages.HomePage;
import utils.DriverFactory;

public class ProdutoSteps {

    private static String valorProduto;
    private static String valorSacola;

    @Dado("que acesso o site da Petz")
    public void queAcessoOSiteDaPetz() {

        DriverFactory.getDriver()
                .get("https://www.petz.com.br");
    }

    @Quando("pesquiso pelo produto {string}")
    public void pesquisoPeloProduto(String produto) {

        HomePage homePage =
                new HomePage(DriverFactory.getDriver());

        System.out.println("Entrou na HomePage");

        // Aceita os cookies caso o banner apareça
        homePage.aceitarCookies();

        System.out.println("Produto pesquisado: " + produto);

        homePage.pesquisarProduto(produto);

        valorProduto =
                homePage.obterPrecoProduto();
    }

    @Quando("adiciono o produto na sacola")
    public void adicionoProdutoNaSacola() {

        HomePage homePage =
                new HomePage(DriverFactory.getDriver());

        homePage.adicionarProdutoSacola();

        valorSacola =
                homePage.obterValorSacola();

        System.out.println("Produto adicionado");
    }

    @Entao("o valor da sacola deve ser igual ao valor do produto")
    public void validarValorDaSacola() {

        System.out.println(
                "Fazendo validação do valor produto -> valor sacola");

        System.out.println("Valor Produto: " + valorProduto);

        System.out.println("Valor Sacola: " + valorSacola);

        assertEquals(
                valorProduto,
                valorSacola,
                "O valor da sacola é diferente do valor do produto."
        );

        System.out.println("VALIDAÇÃO OK");
    }
}