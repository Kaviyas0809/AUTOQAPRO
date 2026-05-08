package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By password = By.id("password");
    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");

    private By address = By.id("address1");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zipcode = By.id("zipcode");
    private By mobile = By.id("mobile_number");

    private By country = By.id("country");

    private By createAccount =
            By.xpath("//button[text()='Create Account']");

    private By successMsg =
            By.xpath("//*[contains(text(),'Account Created')]");

    public void fillAndSubmit(
            String passwordVal,
            String first,
            String last,
            String addr,
            String stateVal,
            String cityVal,
            String zip,
            String mobileVal
    ) {

        driver.findElement(password).sendKeys(passwordVal);

        driver.findElement(firstName).sendKeys(first);

        driver.findElement(lastName).sendKeys(last);

        driver.findElement(address).sendKeys(addr);

        driver.findElement(state).sendKeys(stateVal);

        driver.findElement(city).sendKeys(cityVal);

        driver.findElement(zipcode).sendKeys(zip);

        driver.findElement(mobile).sendKeys(mobileVal);

        new Select(driver.findElement(country))
                .selectByIndex(1);

        // SCROLL DOWN
        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                driver.findElement(createAccount)
        );

        // JAVASCRIPT CLICK
        js.executeScript(
                "arguments[0].click();",
                driver.findElement(createAccount)
        );
    }

    public boolean isAccountCreated() {

        return driver.findElements(successMsg).size() > 0;
    }
}