package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SigninPage {
    private WebDriver driver;

    public SigninPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy()
    private WebElement mob_email_field;

    @FindBy()
    private WebElement password_field;

    public void enterMobileNumber(String mobileNumber) {

    }
    public void enterEmail(String email) {

    }
    public void enterPassword(String password) {

    }
}
