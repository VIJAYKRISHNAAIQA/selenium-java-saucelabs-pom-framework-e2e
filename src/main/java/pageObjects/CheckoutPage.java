package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.CheckoutLocators;

public class CheckoutPage {
    private WebDriver driver;
    public CheckoutPage(WebDriver d){this.driver=d;}
    public void finishCheckout(){driver.findElement(CheckoutLocators.FINISH_BTN).click();}
    public boolean isCheckoutComplete(){return driver.findElement(CheckoutLocators.COMPLETE_HEADER).isDisplayed();}
}
