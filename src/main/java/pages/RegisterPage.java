package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    WebDriver driver;

    By myAccount = By.xpath("//span[text()='My Account']");
    By register = By.linkText("Register");

    public RegisterPage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    public void openRegisterPage() {

        click(myAccount);
        click(register);
    }
}