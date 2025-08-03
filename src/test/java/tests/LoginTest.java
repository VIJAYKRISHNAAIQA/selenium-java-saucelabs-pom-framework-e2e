package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pageFunctions.LoginFunc;
import utils.RetryListener;
import utils.TestDataUtil;

public class LoginTest extends BaseTest {
    @Test(retryAnalyzer = RetryListener.class)
    public void loginTest() throws Exception {
        LoginFunc loginFunc = new LoginFunc(driver);
        loginFunc.login(TestDataUtil.getData("valid.username"), TestDataUtil.getData("valid.password"));

        // Add assertion here
    }
}
