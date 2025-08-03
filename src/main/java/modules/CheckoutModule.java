package modules;
import org.openqa.selenium.WebDriver;
import pageFunctions.*;

public class CheckoutModule {
    private final LoginFunc login;
    private final HomeFunc home;
    private final CartFunc cart;
    private final CheckoutFunc checkout;
    private final RegistrationFunc registration;

    public CheckoutModule(WebDriver driver) {
        login = new LoginFunc(driver);
        home = new HomeFunc(driver);
        cart = new CartFunc(driver);
        checkout = new CheckoutFunc(driver);
        registration = new RegistrationFunc(driver);
    }

    public void purchaseItem(String user, String pass, String fname, String lname, String zip) {
        login.login(user, pass);
        home.addFirstItemToCart();
        home.goToCart();
        cart.proceedToCheckout();
        registration.register(fname, lname, zip);
        checkout.finishCheckout();
    }
}
