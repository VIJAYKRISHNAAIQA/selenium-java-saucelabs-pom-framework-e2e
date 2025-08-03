package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;

public class DriverFactory {
    public static WebDriver getDriver() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", "chrome");
        caps.setCapability("platformName", "Windows 10");
        caps.setCapability("browserVersion", "latest");

        return new RemoteWebDriver(
            new URL("https://USERNAME:ACCESS_KEY@ondemand.saucelabs.com/wd/hub"),
            caps
        );
    }
}
