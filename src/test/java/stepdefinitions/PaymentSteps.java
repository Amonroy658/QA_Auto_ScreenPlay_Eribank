package stepdefinitions;

import com.choucair.app.tasks.RealizaPago;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PaymentSteps {

    @When("se realiza un pago con telefono {string} nombre {string} monto {int} y pais {string}")
    public void seRealizaUnPago(String telefono, String nombre, int porcentaje, String pais) {
        theActorInTheSpotlight().attemptsTo(
                RealizaPago.conDatos(telefono, nombre, porcentaje, pais)
        );
    }
}
