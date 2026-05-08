package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.HomePage;
import com.autoqa.pages.LoginPage;
import com.autoqa.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AuthTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"validuser@gmail.com", "Valid@123", true},
                {"wrong@example.com", "wrongpass", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password, boolean shouldPass) {

        // ✅ FIX: create homePage object
        HomePage homePage = new HomePage(driver);

        LoginPage loginPage = homePage.goToLogin();
        loginPage.loginWith(email, password);

        if (shouldPass) {
            Assert.assertTrue(homePage.isUserLoggedIn());
        } else {
            Assert.assertTrue(loginPage.isLoginErrorDisplayed());
        }
    }

    @Test
    public void testLogout() {

        HomePage homePage = new HomePage(driver);

        LoginPage loginPage = homePage.goToLogin();
        loginPage.loginWith("validuser@gmail.com", "Valid@123");

        Assert.assertTrue(homePage.isUserLoggedIn());

        homePage.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise.com"));
    }

    @Test
    public void testRegistration() {

        HomePage homePage = new HomePage(driver);

        long ts = System.currentTimeMillis();
        String email = "testuser" + ts + "@mailtest.com";

        LoginPage loginPage = homePage.goToLogin();
        RegisterPage registerPage = loginPage.startRegistration("Test User", email);

        registerPage.fillAndSubmit(
                "Test@1234",
                "Test",
                "User",
                "123 Main St",
                "Tamil Nadu",
                "Chennai",
                "600001",
                "9876543210"
        );

        Assert.assertTrue(registerPage.isAccountCreated());
    }
}