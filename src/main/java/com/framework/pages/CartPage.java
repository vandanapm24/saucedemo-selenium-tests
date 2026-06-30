package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    By cartBadge = By.className("shopping_cart_badge");
    By cartIcon = By.className("shopping_cart_link");
    By productTitle = By.className("inventory_item_name");
    By menuButton = By.id("react-burger-menu-btn");
    By aboutLink = By.linkText("About");
    By sortDropdown = By.className("product_sort_container");

    public void addBackpackToCart() {
        driver.findElement(addToCartBackpack).click();
    }

    public String getCartBadgeText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public boolean isProductTitleDisplayed() {
        return driver.findElement(productTitle).isDisplayed();
    }

    public void openMenu() {
        driver.findElement(menuButton).click();
    }

    public boolean isAboutLinkDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(aboutLink)).isDisplayed();
    }

    public void sortByPriceLowToHigh() {
        org.openqa.selenium.support.ui.Select select =
                new org.openqa.selenium.support.ui.Select(driver.findElement(sortDropdown));
        select.selectByVisibleText("Price (low to high)");
    }

    public String getSelectedSortOption() {
        org.openqa.selenium.support.ui.Select select =
                new org.openqa.selenium.support.ui.Select(driver.findElement(sortDropdown));
        return select.getFirstSelectedOption().getText();
    }
}