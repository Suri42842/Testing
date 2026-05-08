package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchPage;
import pages.WishlistPage;

public class WishlistTest extends BaseTest {

    @Test

    public void verifyWishlist() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchProduct("MacBook");

        WishlistPage wishlistPage = new WishlistPage(driver);

        wishlistPage.clickWishlist();

        Assert.assertTrue(wishlistPage.verifyWishlistSuccess());
    }
}