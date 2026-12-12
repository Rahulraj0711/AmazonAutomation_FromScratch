package base;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utilities.ConfigReader;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun=true)
    public void setup() {
        DriverManager.initializeDriver();
        driver=DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.getInstance().getBaseUrl());
    }

    @AfterMethod(alwaysRun=true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
