package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.SearchPage;

public class CartTest extends BaseTest {

    @Test

    public void verifyAddToCart() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchProduct("MacBook");

        CartPage cartPage = new CartPage(driver);

        cartPage.clickAddToCart();

        Assert.assertTrue(cartPage.verifySuccessMessage());
    }
}