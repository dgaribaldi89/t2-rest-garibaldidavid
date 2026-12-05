package pe.edu.cibertec.t2rest;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "pe.edu.cibertec.t2rest.definitions",
        tags = "@CrearPost",
        plugin = {"pretty"}
)
public class RunnerTest {
}
