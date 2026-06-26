package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By campoPesquisa =
            By.id("headerSearch");

    private By botaoCookies =
            By.id("onetrust-accept-btn-handler");

    private By precoProduto =
            By.cssSelector("span[data-testid^='main-price-']");

    private By botaoAdicionarSacola =
            By.cssSelector("button[aria-label='Adicionar produto na sacola']");

    private By valorSacola =
            By.cssSelector(".ptz-header-drawer-bag-footer-subtotal-price");

    public void aceitarCookies() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(
                            ExpectedConditions.elementToBeClickable(botaoCookies))
                    .click();

            System.out.println("Cookies aceitos.");

            Thread.sleep(5000);

        } catch (Exception e) {

            System.out.println("Banner de cookies não apareceu.");
        }
    }

    public void pesquisarProduto(String produto) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(campoPesquisa));

        driver.findElement(campoPesquisa)
                .sendKeys(produto);

        driver.findElement(campoPesquisa)
                .sendKeys(Keys.ENTER);
    }

    public String obterPrecoProduto() {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String valor =
                driver.findElement(precoProduto)
                        .getText();

        System.out.println("Preço capturado: " + valor);

        return valor;
    }

    public void adicionarProdutoSacola() {

        driver.findElement(botaoAdicionarSacola)
                .click();

        System.out.println("Clique na sacola executado");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String obterValorSacola() {

        return driver.findElement(valorSacola)
                .getText();
    }
}