package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By loginLink =
            By.xpath("//a[@href='/login']");

    private By productsLink =
            By.xpath("//a[@href='/products']");

    private By cartLink =
            By.xpath("//a[@href='/view_cart']");

    private By logoutLink =
            By.xpath("//a[@href='/logout']");

    // GO TO LOGIN
    public LoginPage goToLogin() {

        driver.findElement(loginLink).click();

        return new LoginPage(driver);
    }

    // GO TO PRODUCTS
    public ProductsPage goToProducts() {

        driver.findElement(productsLink).click();

        return new ProductsPage(driver);
    }

    // GO TO CART
    public CartPage goToCart() {

        driver.findElement(cartLink).click();

        return new CartPage(driver);
    }

    // LOGOUT
    public void logout() {

        if (driver.findElements(logoutLink).size() > 0) {

            driver.findElement(logoutLink).click();
        }
    }

    // LOGIN CHECK
    public boolean isUserLoggedIn() {

        return driver.getPageSource().contains("Logout");
    }
}