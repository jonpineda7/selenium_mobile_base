package app.support.browsers;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import app.com.hook.Hooks;
import app.support.loadproperties.LoadProperty;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class Browser {

    public static final String USERNAME = LoadProperty.BROWSERSTACK.getProperty("browserstack_name");
    public static final String AUTOMATE_KEY = LoadProperty.BROWSERSTACK.getProperty("browserstack_pass");
    public static final String URL = "https://" + USERNAME + ":" + AUTOMATE_KEY + "@hub-cloud.browserstack.com/wd/hub";
    public static final String ANDROID_URL = "https://" + USERNAME + ":" + AUTOMATE_KEY + "@hub.browserstack.com/wd/hub";
    public static final String IOS_URL = "https://" + USERNAME + ":" + AUTOMATE_KEY + "@hub-cloud.browserstack.com/wd/hub";

    private static String url;


    private static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();
    public AndroidDriver driver_android;

    public static AndroidDriver androidAppium() throws MalformedURLException {
        // Configurar las capacidades requeridas para la sesión del controlador
        DesiredCapabilities caps = new DesiredCapabilities();
        String appiumServerURL = "http://127.0.0.1:4723";

        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "14.0");
        caps.setCapability("deviceName", "Pixel Tablet");
        caps.setCapability("app", "/Users/jonathanpineda/Documents/QA/fe-zcil-mobile-automatizacion/files/app/android/ZCILMobileQAS.apk"); // Ruta de tu archivo APK
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("autoGrantPermissions", true);

        // Crear una instancia del controlador de Appium para dispositivos Android
        driver.set(new AndroidDriver(
                new URL("http://127.0.0.1:4723"), caps
        ));

        // Esperar un tiempo antes de continuar con la ejecución
        waitThread();
        return (AndroidDriver) driver.get();

    }

    public static AndroidDriver androidBrowserstack() throws MalformedURLException {
        // Configurar las capacidades requeridas para la sesión del controlador
        DesiredCapabilities caps = new DesiredCapabilities();

        driver.set(new AndroidDriver(
                new URL(ANDROID_URL), caps
        ));

        // Esperar un tiempo antes de continuar con la ejecución
        waitThread();

        return (AndroidDriver) driver.get();

    }

    public static RemoteWebDriver latestMultipleAppAndroid() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("resolution", LoadProperty.BROWSER.getProperty("resolution"));

        //Nombre de ejecucion en dashboard de browserstack
//        caps.setCapability("project", LoadProperty.BUILD.getProperty("project"));
        caps.setCapability("name", Hooks.NAMEs.get());

  /*      caps.setCapability("build", LoadProperty.BUILD.getProperty("build")
                + " " + LoadProperty.BUILD.getProperty("build_version")
                + " " + LoadProperty.BROWSER.getProperty("browser_chrome")
                + " " + LoadProperty.BROWSER.getProperty("browser_version_latest"));

*/
        waitThread();
        driver.set(new RemoteWebDriver(new URL(URL), caps));
        driver.get().manage().window().maximize();
        driver.get().get(url);
        return driver.get();

    }


    public static void quitDriver() {
        try {
            /**Agregar logica para actualizar el estado de la prueba que acaba de finalizar**/
            driver.get().quit();
            /**Agregar logica para actualizar el estado de la prueba que acaba de finalizar**/
        } catch (Exception e) {
            System.out.println("Fallo el driver al momento de cerrarse. Causa: " + e.getCause());
        }
    }

    public static RemoteWebDriver getDriver() {
        return driver.get();
    }

    /**
     * Codigo para dar una tolerancia de tiempo entre test
     **/
    private static void waitThread() {
        try {
            double valor = Math.floor(Math.random() * 4000) + 1000;
            int a = (int) valor;
            System.out.println("Tiempo de espera entre ejeucion: " + a);
            Thread.sleep(a);
        } catch (Exception e) {
            System.out.println("No se logro agregar Tiempo de espera. Excepcion: " + e.getMessage());
        }

    }

    /**
     * Setear variable url
     * @param flag
     */
    public static void setUrl(String flag) {
        url = LoadProperty.URLs.getProperty("urls." + flag);
    }
}
