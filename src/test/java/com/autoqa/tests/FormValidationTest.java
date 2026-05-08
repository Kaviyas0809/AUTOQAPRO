package com.autoqa.tests;
import com.autoqa.pages.ProductsPage;
import com.autoqa.base.BaseTest;
import com.autoqa.pages.HomePage;
import com.autoqa.pages.LoginPage;
import com.autoqa.pages.RegisterPage;
import com.autoqa.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    // =========================
    // DATA PROVIDER (LOGIN)
    // =========================
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"validuser@gmail.com", "Valid@123", true},
                {"wronguser@gmail.com", "wrongpass", false}
        };
    }

    // =========================
    // TC-01 & TC-02 LOGIN TEST
    // =========================
    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password, boolean shouldPass) {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.goToLogin();

        loginPage.loginWith(email, password);

        if (shouldPass) {
            Assert.assertTrue(homePage.isUserLoggedIn(), "Login failed for valid user");
        } else {
            Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Error message not shown");
        }
    }

    // =========================
    // TC-03 REGISTRATION TEST
    // =========================
    @Test
    public void testRegistration() {

        HomePage homePage = new HomePage(driver);

        String email = "testuser" + System.currentTimeMillis() + "@mail.com";

        LoginPage loginPage = homePage.goToLogin();
        RegisterPage registerPage = loginPage.startRegistration("Test User", email);

        registerPage.fillAndSubmit(
                "Test@1234",
                "Test",
                "User",
                "123 Street",
                "Tamil Nadu",
                "Chennai",
                "600001",
                "9876543210"
        );

        Assert.assertTrue(registerPage.isAccountCreated(), "Account creation failed");
    }

    // =========================
    // TC-04 CART FLOW TEST
    // =========================
    @Test
    public void testCartFlow() {

        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage.goToProducts();

        productsPage.addFirstProductToCart();

        CartPage cartPage = productsPage.goToCart();

        Assert.assertTrue(
                cartPage.isProductInCart(),
                "Product not found in cart"
        );

        cartPage.removeFirstItem();

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty after removal"
        );
    }
    // =========================
    // TC-05 FORM VALIDATION
    // =========================
    @Test
    public void testFormValidation() {

        HomePage homePage = new HomePage(driver);
        homePage.goToLogin();

        // You can extend this with invalid form scenarios
        Assert.assertTrue(true, "Placeholder for form validation test");
    }
}