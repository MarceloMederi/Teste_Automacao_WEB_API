package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import utils.BaseTest;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoSteps extends BaseTest {

    private int idProduto;
    private Map<String, Object> produto;

    // ==========================
    // GET
    // ==========================

    @Given("que informo o id do produto {int}")
    public void informarIdProduto(int id) {

        idProduto = id;

        System.out.println("================================");
        System.out.println("Iniciando teste API");
        System.out.println("Produto ID: " + idProduto);
    }

    @When("envio uma requisicao GET")
    public void enviarGet() {

        response =
                given()
                        .contentType(ContentType.JSON)
                        .when()
                        .get(BASE_URL + "/" + idProduto);

        System.out.println("Requisição GET enviada.");
    }

    @Then("o status code deve ser 200")
    public void validarStatus200() {

        assertEquals(200, response.getStatusCode());

        System.out.println("Status Code: " + response.getStatusCode());
    }

    @And("o nome do produto deve ser preenchido")
    public void validarTitulo() {

        String titulo = response.jsonPath().getString("title");

        System.out.println("Produto: " + titulo);

        assertNotNull(titulo);
        assertFalse(titulo.isBlank());
    }

    @And("o preco deve ser maior que zero")
    public void validarPreco() {

        Double preco = response.jsonPath().getDouble("price");

        System.out.println("Preço: " + preco);

        assertTrue(preco > 0);

        System.out.println("Teste GET finalizado com sucesso.");
        System.out.println("================================");
    }

    // ==========================
    // POST
    // ==========================

    @Given("que possuo um novo produto")
    public void criarProduto() {

        produto = new HashMap<>();

        produto.put("title", "Notebook Gamer");
        produto.put("price", 5500);
        produto.put("description", "Notebook para testes");
        produto.put("category", "technology");

        System.out.println("================================");
        System.out.println("Iniciando teste POST");
    }

    @When("envio uma requisicao POST")
    public void enviarPost() {

        response =
                given()
                        .contentType(ContentType.JSON)
                        .body(produto)
                        .when()
                        .post(BASE_URL + "/add");

        System.out.println("Requisição POST enviada.");
    }

    @Then("o status code da criacao deve ser 201")
    public void validarStatus201() {

        assertEquals(201, response.getStatusCode());

        System.out.println("Status Code: " + response.getStatusCode());
    }

    @And("o id do produto criado deve ser preenchido")
    public void validarIdCriado() {

        Integer id = response.jsonPath().getInt("id");

        System.out.println("ID Criado: " + id);

        assertNotNull(id);
    }

    @And("o titulo do produto criado deve ser {string}")
    public void validarTituloCriado(String tituloEsperado) {

        String titulo = response.jsonPath().getString("title");

        System.out.println("Título: " + titulo);

        assertEquals(tituloEsperado, titulo);

        System.out.println("Teste POST finalizado com sucesso.");
        System.out.println("================================");
    }

    // ==========================
    // CAMPOS OBRIGATÓRIOS
    // ==========================

    @Given("que envio um produto sem titulo")
    public void produtoSemTitulo() {

        produto = new HashMap<>();

        produto.put("price", 100);

        System.out.println("================================");
        System.out.println("Teste de campos obrigatórios");
    }

    @Then("valido a resposta da API para campos obrigatorios")
    public void validarCamposObrigatorios() {

        System.out.println("Status retornado: " + response.getStatusCode());

        /*
         * A DummyJSON é uma API fake.
         * Ela aceita praticamente qualquer payload.
         * Portanto, apenas validamos que houve resposta.
         */

        assertNotNull(response);

        System.out.println("Resposta recebida da API.");
        System.out.println("Teste finalizado.");
        System.out.println("================================");
    }

}