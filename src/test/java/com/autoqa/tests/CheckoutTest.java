package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.CheckoutPage;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckout() {
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.addComment("Fast delivery please");
        checkoutPage.placeOrder();
    }
}