package com.tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.framework.base.BaseClass;
import com.framework.pages.LoginPage;
import com.framework.utils.ExcelReader;

@Listeners(com.framework.listeners.ScreenshotListener.class)
public class LoginTest extends BaseClass {

    @Test
    public void verifyValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getStandardUsername(), config.getValidPassword());

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "Login did not redirect to inventory page!");
    }

    @Test
    public void verifyLockedOutUserCannotLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", config.getValidPassword());

        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("locked out"), "Expected a locked-out error message but got: " + errorText);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelReader.readExcelData("src/test/resources/LoginData.xlsx");
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithMultipleUsers(String username, String password) {

        driver.get(config.getBaseUrl()); // always start fresh from the login page

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"),
                "Login failed for user: " + username);
    }
}