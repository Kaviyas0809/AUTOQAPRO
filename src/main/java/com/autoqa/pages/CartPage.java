package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartRows =
            By.xpath("//tr[@id='product-1']");

    By deleteButton =
            By.className("cart_quantity_delete");

    By emptyText =
            By.xpath("//*[contains(text(),'Cart is empty')]");

    public boolean isProductInCart() {

        return driver.findElements(cartRows)
                .size() > 0;
    }

    public void removeFirstItem() {

        if (driver.findElements(deleteButton)
                .size() > 0) {

            driver.findElement(deleteButton)
                    .click();
        }
    }

    public boolean isCartEmpty() {

        try {

            Thread.sleep(2000);

        } catch (Exception e) {

        }

        return driver.findElements(emptyText)
                .size() > 0;
    }
}