package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExtentReportManager;
import utils.LogUtil;

import java.lang.reflect.Method;
import java.util.logging.Logger;

public class BaseTest {
    public WebDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;
    protected Logger logger;

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentReportManager.getInstance();
    }

    @BeforeMethod
    public void setup(Method method) throws Exception {
        logger = LogUtil.getLogger(this.getClass());
        logger.info("Test started: " + method.getName());

        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getProperty("base.url"));

        test = extent.createTest(method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = utils.ScreenshotUtil.captureScreenshot(driver, result.getName());
            test.fail(result.getThrowable());
            if (screenshotPath != null) {
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
        }

        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}
