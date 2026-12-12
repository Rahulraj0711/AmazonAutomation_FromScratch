package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumWrapper;

public class HomePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    // Home Page Locators
    @FindBy(css = "input#twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(css = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(xpath = "//span[contains(@class,'cart-icon')]")
    private WebElement cartIcon;

    @FindBy(xpath = "//span[contains(normalize-space(),'sign in')]")
    private WebElement signinLink;

    @FindBy(css = "span.nav-action-inner")
    private WebElement signinButton;

    public void searchItem(String searchText) {
        SeleniumWrapper.sendKeys(searchBox, searchText);
        SeleniumWrapper.click(searchButton);
    }

    public void navigateToSigninPageByLink() {
        SeleniumWrapper.click(signinLink);
    }

    public void navigateToSigninPageByButton() {
        SeleniumWrapper.hoverOverElement(driver, signinLink);
        SeleniumWrapper.click(signinButton);
    }


}
