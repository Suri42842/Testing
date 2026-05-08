package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test

    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        ConfigReader configReader = new ConfigReader();

        loginPage.openLoginPage();

        loginPage.enterEmail(configReader.getEmail());

        loginPage.enterPassword(configReader.getPassword());

        loginPage.clickLoginButton();
    }
}