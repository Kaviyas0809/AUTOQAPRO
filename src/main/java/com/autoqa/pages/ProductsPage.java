package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.autoqa.pages.ProductsPage;
public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("search_product");

    By searchButton = By.id("submit_search");

    By searchedProducts =
            By.xpath("//div[@class='features_items']");

    By firstAddToCart =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    By continueShopping =
            By.xpath("//button[text()='Continue Shopping']");

    By cartLink =
            By.xpath("//a[@href='/view_cart']");

    public void search(String productName) {

        driver.findElement(searchBox).sendKeys(productName);

        driver.findElement(searchButton).click();
    }

    public boolean areResultsDisplayed() {

        return !driver.findElements(searchedProducts).isEmpty();
    }

    public void addFirstProductToCart() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        driver.findElement(firstAddToCart).click();

        try {

            Thread.sleep(2000);

            driver.findElement(continueShopping).click();

        } catch (Exception e) {

            System.out.println("Popup not displayed");
        }
    }

    public CartPage goToCart() {

        driver.findElement(cartLink).click();

        return new CartPage(driver);
    }
}