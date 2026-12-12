package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import utilities.ConfigReader;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driverThread=new ThreadLocal<>();

    private DriverManager() {}

    public static void initializeDriver() {
        String browser= ConfigReader.getInstance().getBrowser().toLowerCase();
        switch(browser) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if(ConfigReader.getInstance().isHeadless()) {
                    chromeOptions.addArguments("headless");
                }
                driverThread.set(new ChromeDriver(chromeOptions));
                break;
            case "firefox":
                driverThread.set(new FirefoxDriver());
                break;
            case "edge":
                driverThread.set(new EdgeDriver());
                break;
            case "brave":
                ChromeOptions braveOptions = new ChromeOptions();
                braveOptions.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
                driverThread.set(new ChromeDriver(braveOptions));
                break;
            case "safari":
                driverThread.set(new SafariDriver());
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
        WebDriver driver=driverThread.get();
        if(driver!=null) {
            driver.quit();
            driverThread.remove();
        }
    }
}