package api.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import static org.assertj.core.api.Assertions.assertThat;

public class PostSteps {

    private String baseUrl;
    private Response response;

    @Given("que consumo el servicio de posts")
    public void consumirServicio() {
        baseUrl = "https://jsonplaceholder.typicode.com";
    }

    @When("realizo una petición GET al recurso {string}")
    public void realizarPeticionGet(String recurso) {
        response = SerenityRest.given()
                .baseUri(baseUrl)
                .when()
                .get(recurso);
        System.out.println("GET " + baseUrl + recurso + " -> " + response.getStatusCode());
    }

    @Then("el código de respuesta debe ser {int}")
    public void validarCodigo(int codigoEsperado) {
        assertThat(response.getStatusCode()).isEqualTo(codigoEsperado);
    }

    @And("la respuesta no debe estar vacía")
    public void validarRespuestaNoVacia() {
        assertThat(response.jsonPath().getList("$")).isNotEmpty();
        System.out.println("Cantidad de posts: " + response.jsonPath().getList("$").size());
    }
}
