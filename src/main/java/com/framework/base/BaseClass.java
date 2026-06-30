package com.framework.base;

import org.openqa.selenium.WebDriver;
import com.framework.config.ConfigManager;
import com.framework.driver.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    // Every test class that extends BaseClass will get this driver variable
    public WebDriver driver;
    public ConfigManager config;

    @BeforeMethod
    public void setUp() {
        config = new ConfigManager();
        String browserName = config.getBrowser();   // reads "chrome" from config.properties
        driver = DriverFactory.getDriver(browserName);
        driver.get(config.getBaseUrl());             // opens the SauceDemo website
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();   // closes the browser after each test
        }
    }
}