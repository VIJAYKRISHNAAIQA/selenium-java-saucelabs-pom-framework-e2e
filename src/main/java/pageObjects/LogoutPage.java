package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.LogoutLocators;

public class LogoutPage {
    private WebDriver driver;
    public LogoutPage(WebDriver d){this.driver=d;}
    public void logout(){
        driver.findElement(LogoutLocators.MENU_BUTTON).click();
        driver.findElement(LogoutLocators.LOGOUT_LINK).click();
    }
}
