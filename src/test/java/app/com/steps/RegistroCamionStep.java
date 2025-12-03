package app.com.steps;

import app.pages.mobile.RegistroCamion;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.json.JSONArray;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public class RegistroCamionStep {
    private List<String[]> data;
    private JSONArray dataapi;
    private static int currentIndex;
    private Scenario currentScenario;

    @Before
    public void setUp(Scenario scenario) {
        // Este método se ejecutará antes de cada escenario
        this.currentScenario = scenario;
    }

    @Then("^Click en Registrarse$")
    public void clickRegistrarse() throws URISyntaxException, IOException, InterruptedException {
        RegistroCamion cp = new RegistroCamion();
        cp.clickRegistrar();
    }

    @And("^Click en Comenzar$")
    public void clickComenzar() throws URISyntaxException, IOException, InterruptedException {
        RegistroCamion cp = new RegistroCamion();
        cp.clickComenzar();
    }

    @And("^Ingresar Email y Contraseña$")
    public void ingresarMailPass() throws URISyntaxException, IOException, InterruptedException {
        RegistroCamion cp = new RegistroCamion();
        cp.ingresarMailPassword();
    }

    @And("^Click en Continuar$")
    public void clickContinuar() throws URISyntaxException, IOException, InterruptedException {
        RegistroCamion cp = new RegistroCamion();
        cp.clickContinuar();
    }

    @And("^Completar datos para cuenta$")
    public void completarDatosCuenta() throws URISyntaxException, IOException, InterruptedException {
        RegistroCamion cp = new RegistroCamion();
        cp.ingresarDatosCuenta();
    }
}
