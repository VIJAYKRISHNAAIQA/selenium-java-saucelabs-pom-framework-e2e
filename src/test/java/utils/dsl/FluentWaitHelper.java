package utils.dsl;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;

public class FluentWaitHelper {
    private final WebDriver driver;
    private WebElement lastEl;

    public FluentWaitHelper(WebDriver driver) {
        this.driver = driver;
    }

    public FluentWaitHelper forElement(By locator) {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(30))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(NoSuchElementException.class);
        lastEl = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return this;
    }

    public FluentWaitHelper click() {
        lastEl.click();
        return this;
    }

    public FluentWaitHelper type(String text) {
        lastEl.sendKeys(text);
        return this;
    }

    public FluentWaitHelper scrollIntoView() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", lastEl);
        return this;
    }
}
