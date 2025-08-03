package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", ConfigReader.getProperty("browser"));
        caps.setCapability("platformName", ConfigReader.getProperty("platform"));
        caps.setCapability("browserVersion", ConfigReader.getProperty("version"));

        WebDriver wd = new RemoteWebDriver(
                new URL("https://" + ConfigReader.getProperty("sauce.username") + ":" +
                        ConfigReader.getProperty("sauce.accesskey") + "@ondemand.saucelabs.com/wd/hub"),
                caps);
        driver.set(wd);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        driver.get().quit();
        driver.remove();
    }
}
