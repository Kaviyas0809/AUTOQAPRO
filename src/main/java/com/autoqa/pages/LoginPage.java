package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // LOGIN
    private By emailField =
            By.xpath("//input[@data-qa='login-email']");

    private By passwordField =
            By.xpath("//input[@data-qa='login-password']");

    private By loginButton =
            By.xpath("//button[@data-qa='login-button']");

    private By loginError =
            By.xpath("//*[contains(text(),'incorrect')]");

    // SIGNUP
    private By signupName =
            By.name("name");

    private By signupEmail =
            By.xpath("//input[@data-qa='signup-email']");

    private By signupButton =
            By.xpath("//button[@data-qa='signup-button']");

    // LOGIN METHOD
    public void loginWith(String email, String password) {

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        // SCROLL TO BUTTON
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        driver.findElement(loginButton)
                );

        // JS CLICK FIX FOR ADS ISSUE
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        driver.findElement(loginButton)
                );
    }

    // LOGIN ERROR
    public boolean isLoginErrorDisplayed() {

        return driver.findElements(loginError).size() > 0;
    }

    // REGISTRATION
    public RegisterPage startRegistration(String name, String email) {

        driver.findElement(signupName).sendKeys(name);

        driver.findElement(signupEmail).sendKeys(email);

        // JS CLICK FIX
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        driver.findElement(signupButton)
                );

        return new RegisterPage(driver);
    }
}