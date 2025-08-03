package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.RegistrationPage;

public class RegistrationFunc {
    private final RegistrationPage page;
    public RegistrationFunc(WebDriver d){page = new RegistrationPage(d);}
    public void register(String fname, String lname, String zip){
        page.register(fname, lname, zip);
    }
}
