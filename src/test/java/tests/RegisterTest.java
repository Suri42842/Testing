package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test

    public void verifyRegisterPage() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.openRegisterPage();
    }
}