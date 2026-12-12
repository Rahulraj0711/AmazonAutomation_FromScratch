package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.List;

public class SeleniumWrapper {

    public static WebElement findElement(WebDriver driver, By locator) {
        return driver.findElement(locator);
    }

    public static List<WebElement> findElements(WebDriver driver, By locator) {
        return driver.findElements(locator);
    }

    public static void click(WebElement element) {
        element.click();
    }

    public static void explicitWait(WebDriver driver, ExpectedCondition<Boolean> condition) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInstance().getExplicitWait()));
        wait.until(condition);
    }

    public static void hoverOverElement(WebDriver driver, WebElement element) {
        Actions actions=new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public static void get(WebDriver driver, String url) {
        driver.get(url);
    }

    public static void sendKeys(WebElement element, String value) {
        element.sendKeys(value);
    }
}
