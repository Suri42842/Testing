package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {

    WebDriver driver;

    By searchBox = By.name("search");

    By searchButton = By.cssSelector("button.btn.btn-default.btn-lg");

    By productResult = By.cssSelector(".product-thumb");

    public SearchPage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    public void searchProduct(String product) {

        type(searchBox, product);

        click(searchButton);
    }

    public boolean isProductDisplayed() {

        return isDisplayed(productResult);
    }
}