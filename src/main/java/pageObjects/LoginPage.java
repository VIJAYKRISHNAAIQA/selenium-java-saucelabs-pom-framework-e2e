package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.LoginLocators;

public class LoginPage {
    private WebDriver driver;
    public LoginPage(WebDriver d){this.driver=d;}
    public void enterUser(String u){driver.findElement(LoginLocators.USER).sendKeys(u);}
    public void enterPass(String p){driver.findElement(LoginLocators.PASS).sendKeys(p);}
    public void clickLogin(){driver.findElement(LoginLocators.BTN).click();}
}
