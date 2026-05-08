package pages;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class WishlistPage extends BasePage {
    WebDriver driver;
    By wishlistButton =
            By.xpath("(//button[@data-original-title='Add to Wish List'])[1]");
    By successMessage =
            By.cssSelector(".alert-success");
    public WishlistPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void clickWishlist() {
        click(wishlistButton);
    }
    public boolean verifyWishlistSuccess() {
        return isDisplayed(successMessage);
    }
}