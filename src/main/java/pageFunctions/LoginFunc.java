package pageFunctions;

import org.openqa.selenium.WebDriver;
import pageObjects.LoginPage;

public class LoginFunc {
    private final LoginPage page;
    public LoginFunc(WebDriver d){page = new LoginPage(d);}
    public void login(String u, String p){
        page.enterUser(u);
        page.enterPass(p);
        page.clickLogin();
    }
}
