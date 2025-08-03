package tests;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageFunctions.LoginFunc;
import utils.TestDataUtil;

public class DataProviderTest extends BaseTest {

    @Test(dataProvider = "loginData", retryAnalyzer = utils.RetryListener.class)
    public void multipleLoginTest(String username, String password) throws Exception {
        LoginFunc loginFunc = new LoginFunc(driver);
        loginFunc.login(username, password);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {TestDataUtil.getData("valid.username"), TestDataUtil.getData("valid.password")},
            {TestDataUtil.getData("invalid.username"), TestDataUtil.getData("invalid.password")},
            {"problem_user", "secret_sauce"}
        };
    }
}
