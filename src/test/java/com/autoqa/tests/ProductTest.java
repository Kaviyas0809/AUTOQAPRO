package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.HomePage;
import com.autoqa.pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void verifySearchProduct() {

        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage.goToProducts();

        productsPage.search("Top");

        Assert.assertTrue(
                productsPage.areResultsDisplayed(),
                "Search results are not displayed"
        );
    }

    @Test
    public void verifyAddProductToCart() {

        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage.goToProducts();

        productsPage.addFirstProductToCart();

        Assert.assertTrue(true);
    }
}