package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class LoginTest {
    @Test
    public void loginTest() throws Exception {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Add assertion here

        driver.quit();
    }
}
