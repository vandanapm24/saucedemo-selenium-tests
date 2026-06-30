package com.tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.framework.base.BaseClass;
import com.framework.pages.LoginPage;
import com.framework.pages.CartPage;

@Listeners(com.framework.listeners.ScreenshotListener.class)
public class CartTest extends BaseClass {

    CartPage cartPage;

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getStandardUsername(), config.getValidPassword());
        cartPage = new CartPage(driver);
    }

    @Test
    public void verifyAddingItemToCart() {
        cartPage.addBackpackToCart();
        Assert.assertEquals(cartPage.getCartBadgeText(), "1", "Cart badge did not show 1 item!");
    }

    @Test
    public void verifyProductTitleIsDisplayed() {
        Assert.assertTrue(cartPage.isProductTitleDisplayed(), "Product title was not displayed!");
    }

    @Test
    public void verifyAddToCartButtonUsingCssSelector() {
        cartPage.addBackpackToCart();
        Assert.assertEquals(cartPage.getCartBadgeText(), "1");
    }

    @Test
    public void verifyMenuButtonUsingXpath() {
        cartPage.openMenu();
        Assert.assertTrue(cartPage.isAboutLinkDisplayed(), "About link not visible after opening menu!");
    }

    @Test
    public void verifyAboutLinkUsingLinkText() {
        cartPage.openMenu();
        Assert.assertTrue(cartPage.isAboutLinkDisplayed(), "About link not found via link text!");
    }

    @Test
    public void verifyMultipleButtonsExist() {
        int buttonCount = driver.findElements(org.openqa.selenium.By.tagName("button")).size();
        Assert.assertTrue(buttonCount > 0, "No buttons found on the page!");
    }

    @Test
    public void verifySortDropdownLowToHigh() {
        cartPage.sortByPriceLowToHigh();
        Assert.assertEquals(cartPage.getSelectedSortOption(), "Price (low to high)", "Dropdown did not select correctly!");
    }
}