package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchTest extends BaseTest {

    @Test

    public void verifySearch() {

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchProduct("MacBook");

        Assert.assertTrue(searchPage.isProductDisplayed());
    }
}