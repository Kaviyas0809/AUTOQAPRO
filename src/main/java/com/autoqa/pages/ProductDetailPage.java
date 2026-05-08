package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage {

    WebDriver driver;

    By productName =
            By.xpath("//div[@class='product-information']/h2");

    By productPrice =
            By.xpath("//div[@class='product-information']//span/span");

    public ProductDetailPage(WebDriver driver) {

        this.driver = driver;
    }

    // VERIFY NAME
    public boolean isProductNameDisplayed() {

        return driver.findElement(productName)
                .isDisplayed();
    }

    // VERIFY PRICE
    public boolean isPriceDisplayed() {

        return driver.findElement(productPrice)
                .isDisplayed();
    }
}