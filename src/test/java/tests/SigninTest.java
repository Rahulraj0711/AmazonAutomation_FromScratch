package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SigninPage;

public class SigninTest extends BaseTest {
    @Test
    public void verifySuccessfulSignin() {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToSigninPageByButton();

    }

}
