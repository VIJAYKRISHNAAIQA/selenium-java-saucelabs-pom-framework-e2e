package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.RegistrationLocators;

public class RegistrationPage {
    private WebDriver driver;
    public RegistrationPage(WebDriver d){this.driver=d;}
    public void register(String fname, String lname, String zip){
        driver.findElement(RegistrationLocators.FIRST_NAME).sendKeys(fname);
        driver.findElement(RegistrationLocators.LAST_NAME).sendKeys(lname);
        driver.findElement(RegistrationLocators.POSTAL_CODE).sendKeys(zip);
        driver.findElement(RegistrationLocators.CONTINUE_BTN).click();
    }
}
