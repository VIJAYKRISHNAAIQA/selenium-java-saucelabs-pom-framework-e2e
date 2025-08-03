package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.LogoutPage;

public class LogoutFunc {
    private final LogoutPage page;
    public LogoutFunc(WebDriver d){page = new LogoutPage(d);}
    public void logout(){
        page.logout();
    }
}
