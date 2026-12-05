package pe.edu.cibertec.t2rest.steps;

import io.restassured.http.ContentType;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import pe.edu.cibertec.t2rest.model.PostRequest;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class CrearPostSteps {

    private static final String ENDPOINT = "https://jsonplaceholder.typicode.com/posts";
    private String endpoint;

    @Step("Preparar el servicio REST de publicaciones")
    public void prepararServicio() {
        endpoint = ENDPOINT;
    }

    @Step("Enviar la solicitud POST de creación de publicación")
    public void crearPublicacion(PostRequest publicacion) {
        SerenityRest.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(publicacion)
                .when()
                .post(endpoint);
    }

    @Step("Verificar código HTTP {0}")
    public void verificarCodigoHttp(int codigo) {
        SerenityRest.then().statusCode(codigo);
    }

    @Step("Verificar el título devuelto por la API")
    public void verificarTitulo(String titulo) {
        SerenityRest.then().body("title", equalTo(titulo));
    }

    @Step("Verificar que se generó un identificador positivo")
    public void verificarIdGenerado() {
        SerenityRest.then()
                .body("id", notNullValue())
                .body("id", greaterThan(0));
    }
}
