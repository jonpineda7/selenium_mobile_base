package app.pages.mobile;

import app.support.browsers.Browser;
import app.support.loadproperties.LoadProperty;
import app.support.utils.ScreenShot;
import app.support.utils.Telegram;
import app.support.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;

public class RegistroCamion {
    @FindBy(xpath = "//android.widget.TextView[contains(@text, 'Inicia Sesión')]")
    private WebElement iniciosesion;
    @FindBy(id = "nombre")
    private WebElement nombre;
    WaitUtils wu;
    private ScreenShot sc = new ScreenShot();
    private Telegram tl = new Telegram();
    private String userName = LoadProperty.BROWSERSTACK.getProperty("browserstack_name");
    private String build_version = LoadProperty.BUILD.getProperty("build_version");

    @AndroidBy(id = "Registrarse")
    @iOSXCUITFindBy(accessibility = "AtButton")
    WebElement btnRegister;


    public RegistroCamion() {
        PageFactory.initElements(new AppiumFieldDecorator(Browser.getDriver(), Duration.ofSeconds(10)), this);
        PageFactory.initElements(Browser.getDriver(), this);
    }

    public void ingresarMailPassword() throws URISyntaxException, IOException, InterruptedException {
        wu = new WaitUtils();

        try {
            Thread.sleep(5000);
            WebElement elementMail = Browser.getDriver().findElement(new By.ByXPath("//android.widget.EditText[@resource-id=\"j_username\"]"));
            elementMail.sendKeys("jpineda@gasco.cl");

            Thread.sleep(5000);
            WebElement elementPassword = Browser.getDriver().findElement(new AppiumBy.ByXPath("//android.widget.EditText[@resource-id='j_password']"));
            elementPassword.sendKeys("Testing2024");

            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("Problemas al ingresar Mail y Password: " + e.getMessage());
            Thread.sleep(1000);
        }
    }

    public void clickRegistrar() throws URISyntaxException, IOException, InterruptedException {
        wu = new WaitUtils();

        try {
            // Esperar un poco para que la aplicación se cargue completamente
            Thread.sleep(3000);
            //realizar click en botón registrar
            WebElement element = Browser.getDriver().findElement(new AppiumBy.ByAccessibilityId("Registrarse"));
            element.click();
        } catch (Exception e) {
            System.out.println("Problemas al hacer click en Registrarse: " + e.getMessage());
            Thread.sleep(1000);
        }
    }

    public void clickComenzar() throws URISyntaxException, IOException, InterruptedException {
        wu = new WaitUtils();

        try {
            Thread.sleep(3000);
            //Click en botón Comenzar
            WebElement elementr = Browser.getDriver().findElement(new AppiumBy.ByAccessibilityId("Comenzar"));
            elementr.click();
        } catch (Exception e) {
            System.out.println("Problemas al hacer click en Comenzar: " + e.getMessage());
            Thread.sleep(1000);
        }
    }

    public void clickContinuar() throws URISyntaxException, IOException, InterruptedException {
        wu = new WaitUtils();

        try {
            Thread.sleep(3000);
            //Click en botón Comenzar
            WebElement elementc = Browser.getDriver().findElement(new AppiumBy.ByAccessibilityId("Continuar"));
            elementc.click();
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Problemas al hacer click en Continuar: " + e.getMessage());
            Thread.sleep(1000);
        }
    }

    public void ingresarDatosCuenta() throws URISyntaxException, IOException, InterruptedException {
        wu = new WaitUtils();

        try {
            Thread.sleep(3000);
            //Ingresar Rut
            WebElement elementRut = Browser.getDriver().findElement(new By.ByXPath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup/android.widget.EditText"));
            elementRut.sendKeys("15609462-5");
            //Ingresar Número documento
            WebElement elementND = Browser.getDriver().findElement(new By.ByXPath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup/android.widget.EditText"));
            elementND.sendKeys("15609462-5");
            //Ingresar Nombre
            WebElement elementName = Browser.getDriver().findElement(new By.ByXPath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.EditText"));
            elementName.sendKeys("15609462-5");
            //Ingresar Apellido
            WebElement elementLastname = Browser.getDriver().findElement(new By.ByXPath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.EditText"));
            elementLastname.sendKeys("15609462-5");
            //Ingresar Telefono
            WebElement elementPhone = Browser.getDriver().findElement(new By.ByXPath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[5]/android.view.ViewGroup/android.widget.EditText"));
            elementPhone.sendKeys("15609462-5");
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Problemas al hacer click en Continuar: " + e.getMessage());
            Thread.sleep(1000);
        }
    }
}
