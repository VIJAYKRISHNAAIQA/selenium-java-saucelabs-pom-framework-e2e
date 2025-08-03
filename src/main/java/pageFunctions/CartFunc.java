package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.CartPage;

public class CartFunc {
    private final CartPage page;
    public CartFunc(WebDriver d){page = new CartPage(d);}
    public boolean isItemInCart(){
        return page.isItemInCart();
    }
    public void proceedToCheckout(){
        page.proceedToCheckout();
    }
}
