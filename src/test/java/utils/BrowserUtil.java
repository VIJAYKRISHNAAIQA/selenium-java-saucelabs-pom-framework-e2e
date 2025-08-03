package utils;

import org.openqa.selenium.*;

import java.util.Set;

public class BrowserUtil {
    public static void scrollBy(WebDriver driver, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    public static Object getLocalStorage(WebDriver driver, String key) {
        return ((JavascriptExecutor) driver).executeScript("return window.localStorage.getItem(arguments[0]);", key);
    }

    public static void setLocalStorage(WebDriver driver, String key, String value) {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.setItem(arguments[0], arguments[1]);", key, value);
    }

    public static Set<Cookie> getAllCookies(WebDriver driver) {
        return driver.manage().getCookies();
    }

    public static void addCookie(WebDriver driver, Cookie cookie) {
        driver.manage().addCookie(cookie);
    }

    public static void deleteAllCookies(WebDriver driver) {
        driver.manage().deleteAllCookies();
    }
}
