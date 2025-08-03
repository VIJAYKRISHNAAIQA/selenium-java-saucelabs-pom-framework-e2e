package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.HomePage;

public class HomeFunc {
    private final HomePage page;
    public HomeFunc(WebDriver d){page = new HomePage(d);}
    public void addFirstItemToCart(){
        page.addFirstItemToCart();
    }
    public void goToCart(){
        page.goToCart();
    }
}
