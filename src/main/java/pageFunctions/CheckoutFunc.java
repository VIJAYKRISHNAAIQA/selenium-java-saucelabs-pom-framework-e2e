package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.CheckoutPage;

public class CheckoutFunc {
    private final CheckoutPage page;
    public CheckoutFunc(WebDriver d){page = new CheckoutPage(d);}
    public void finishCheckout(){
        page.finishCheckout();
    }
    public boolean isCheckoutComplete(){
        return page.isCheckoutComplete();
    }
}
