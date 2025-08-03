package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.CartLocators;

public class CartPage {
    private WebDriver driver;
    public CartPage(WebDriver d){this.driver=d;}
    public boolean isItemInCart(){return driver.findElement(CartLocators.CART_ITEM).isDisplayed();}
    public void proceedToCheckout(){driver.findElement(CartLocators.CHECKOUT_BTN).click();}
}
