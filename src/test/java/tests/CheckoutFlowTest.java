package tests;

import base.BaseTest;
import modules.CheckoutModule;
import org.testng.annotations.Test;
import utils.DataFakerUtil;
import utils.RetryListener;
import utils.TestDataUtil;

public class CheckoutFlowTest extends BaseTest {

    @Test(retryAnalyzer = RetryListener.class)
    public void checkoutFlowTest() throws Exception {
        CheckoutModule checkoutModule = new CheckoutModule(driver);
        checkoutModule.purchaseItem(
                TestDataUtil.getData("valid.username"),
                TestDataUtil.getData("valid.password"),
                DataFakerUtil.firstName(),
                DataFakerUtil.lastName(),
                DataFakerUtil.zipCode()
        );

        // Add assertion here
    }
}
