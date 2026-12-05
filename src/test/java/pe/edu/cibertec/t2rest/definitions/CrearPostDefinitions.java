package pe.edu.cibertec.t2rest.definitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.t2rest.model.PostRequest;
import pe.edu.cibertec.t2rest.steps.CrearPostSteps;

public class CrearPostDefinitions {

    @Steps
    CrearPostSteps crearPostSteps;

    @Dado("que está disponible el servicio REST para publicaciones")
    public void prepararServicioDePublicaciones() {
        crearPostSteps.prepararServicio();
    }

    @Cuando("envío una publicación con título {string}, contenido {string} y usuario {int}")
    public void enviarPublicacion(String titulo, String contenido, int usuario) {
        PostRequest solicitud = new PostRequest(titulo, contenido, usuario);
        crearPostSteps.crearPublicacion(solicitud);
    }

    @Entonces("la respuesta debe tener el código HTTP {int}")
    public void validarCodigoHttp(int codigo) {
        crearPostSteps.verificarCodigoHttp(codigo);
    }

    @Y("el título de respuesta debe ser {string}")
    public void validarTitulo(String titulo) {
        crearPostSteps.verificarTitulo(titulo);
    }

    @Y("debe generarse un identificador mayor a cero")
    public void validarIdentificador() {
        crearPostSteps.verificarIdGenerado();
    }
}
