package pageObjects;

import org.openqa.selenium.WebDriver;
import pageLocators.HomeLocators;

public class HomePage {
    private WebDriver driver;
    public HomePage(WebDriver d){this.driver=d;}
    public void addFirstItemToCart(){driver.findElement(HomeLocators.ADD_TO_CART_BTN).click();}
    public void goToCart(){driver.findElement(HomeLocators.CART_LINK).click();}
}
