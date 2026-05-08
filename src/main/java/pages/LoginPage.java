package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    WebDriver driver;

    By myAccount = By.xpath("//span[text()='My Account']");

    By login = By.linkText("Login");

    By email = By.id("input-email");

    By password = By.id("input-password");

    By loginButton = By.cssSelector("input.btn.btn-primary");

    public LoginPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    public void openLoginPage() {

        click(myAccount);

        click(login);
    }

    public void enterEmail(String userEmail) {

        type(email, userEmail);
    }

    public void enterPassword(String userPassword) {

        type(password, userPassword);
    }

    public void clickLoginButton() {

        click(loginButton);
    }
}