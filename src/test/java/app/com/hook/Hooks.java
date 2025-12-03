package app.com.hook;

import app.support.utils.ActualizarBuildVersion;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import app.support.browsers.Browser;
import app.support.loadproperties.LoadProperty;

import java.util.HashMap;

public class Hooks {
    WebDriver webDriver;

    private static HashMap<Integer, String> SCENARIOS;
    private static ThreadLocal<String> NAMESCENARIO = new ThreadLocal<>();
    public static ThreadLocal<String> NAMEs = new ThreadLocal<>();


    public Hooks() {
        if (SCENARIOS == null)
            SCENARIOS = new HashMap<Integer, String>();
    }

    @Before
    public void beforeHook(Scenario scenario) {
        LoadProperty.runProperties();
        addScenario(scenario.getName());
        NAMESCENARIO.set(scenario.getName());
        NAMEs.set(NAMESCENARIO.get());
        /**
         * Actualizar build_version
         */
        ActualizarBuildVersion actualizador = new ActualizarBuildVersion();
        actualizador.actualizarBuild();
    }

    private void addScenario(String scenario) {
        Thread currentThread = Thread.currentThread();
        int threadID = currentThread.hashCode();
        SCENARIOS.put(threadID, scenario);
    }

    @Given("^open App Android Appium$")
    public void openAppAndroid() throws Exception {
        System.out.println("Ejecutando: " + NAMEs.get());
        webDriver = Browser.androidAppium();
    }

    @Given("^open App Android Browserstack$")
    public void openAppAndroidBrowserStack() throws Exception {
        System.out.println("Ejecutando: " + NAMEs.get());
        webDriver = Browser.androidBrowserstack();
    }

    @Given("open BrowserStack Multiple")
    public void openMultipleBrowser() throws Exception {
        System.out.println("Ejecutando: " + NAMEs.get());
        webDriver = Browser.latestMultipleAppAndroid();
    }

    @Given("^Mi Campania$")
    public void setUrlMiCampania() throws Exception {
        Browser.setUrl("gasco_campania");
    }

    @Given("^Registrar Numero$")
    public void setUrlRegisterPhoneNumber() throws Exception {
        Browser.setUrl("gasco_registro");
    }

    @Given("^Quemar Cupon$")
    public void setUrlBurnCoupon() throws Exception {
        Browser.setUrl("gasco_quemarcupon");
    }

    @Given("^Cargar Gasconnect$")
    public void setUrlGasconnect() throws Exception {
        Browser.setUrl("gasco_gascopack");
    }

    @Given("^Cargar Zcil")
    public void setUrlZcil() throws Exception {
        Browser.setUrl("gasco_gascopack");
    }

    @After
    public void quitDriver() {
        if (Browser.getDriver() != null) {
            Browser.quitDriver();
        } else {
            System.out.println("Navegador sin abrir");
        }
    }
}
