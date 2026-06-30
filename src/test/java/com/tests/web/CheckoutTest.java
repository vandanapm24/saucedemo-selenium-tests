package com.tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.framework.base.BaseClass;
import com.framework.pages.LoginPage;
import com.framework.pages.CartPage;
import com.framework.pages.CheckoutPage;
import com.framework.utils.ExcelReader;

@Listeners(com.framework.listeners.ScreenshotListener.class)
public class CheckoutTest extends BaseClass {

    CartPage cartPage;
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getStandardUsername(), config.getValidPassword());
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    public void verifyEndToEndCheckout() {

        cartPage.addBackpackToCart();
        cartPage.goToCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Did not navigate to cart page!");

        checkoutPage.clickCheckout();
        checkoutPage.fillCheckoutInfo("Jane", "Doe", "94107");

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"), "Did not reach checkout overview page!");

        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!", "Order confirmation message did not match!");
    }

    @Test
    public void verifyCheckoutFailsWithoutPostalCode() {

        cartPage.addBackpackToCart();
        cartPage.goToCart();
        checkoutPage.clickCheckout();

        checkoutPage.enterFirstName("Jane");
        checkoutPage.enterLastName("Doe");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"), "Expected postal code validation error!");
    }

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() {
        return ExcelReader.readExcelData("src/test/resources/CheckoutData.xlsx");
    }

    @Test(dataProvider = "checkoutData")
    public void verifyCheckoutWithMultipleUsers(String firstName, String lastName, String postalCode) {

        driver.get(config.getBaseUrl()); // start fresh
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getStandardUsername(), config.getValidPassword());

        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        cartPage.addBackpackToCart();
        cartPage.goToCart();
        checkoutPage.clickCheckout();
        checkoutPage.fillCheckoutInfo(firstName, lastName, postalCode);

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"),
                "Checkout failed for: " + firstName + " " + lastName);

        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }
}