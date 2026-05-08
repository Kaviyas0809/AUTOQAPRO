package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.CartPage;
import com.autoqa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void testCartFlow() {

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Example flow (adjust based on your app)
        homePage.goToLogin(); // or navigate to product page if needed

        // Assertions
        Assert.assertTrue(cartPage.isCartEmpty());
    }
}