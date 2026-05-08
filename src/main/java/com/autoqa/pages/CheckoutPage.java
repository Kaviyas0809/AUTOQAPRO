package com.autoqa.pages;

import com.autoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    private final By commentBox = By.name("message");
    private final By placeOrderBtn = By.id("placeOrder");

    public void addComment(String comment) {
        type(commentBox, comment);
    }

    public void placeOrder() {
        click(placeOrderBtn);
    }
}