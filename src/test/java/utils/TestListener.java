package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import base.BaseTest;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).driver;

        try {
            ScreenshotUtil.captureScreenshot(driver, result.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
