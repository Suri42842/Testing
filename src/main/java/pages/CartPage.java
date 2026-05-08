package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    WebDriver driver;

    By addToCart = By.xpath("(//button[contains(@onclick,'cart.add')])[1]");

    By successMessage = By.cssSelector(".alert-success");

    public CartPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    public void clickAddToCart() {

        click(addToCart);
    }

    public boolean verifySuccessMessage() {

        return isDisplayed(successMessage);
    }
}