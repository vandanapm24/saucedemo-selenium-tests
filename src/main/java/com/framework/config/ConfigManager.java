package com.framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    // This object will hold all our settings after we read the file
    Properties properties;

    // This constructor runs automatically when we create a new ConfigManager
    public ConfigManager() {
        try {
            FileInputStream file = new FileInputStream("src/main/resources/config.properties");
            properties = new Properties();
            properties.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getStandardUsername() {
        return properties.getProperty("standard.username");
    }

    public String getLockedOutUsername() {
        return properties.getProperty("locked.out.username");
    }

    public String getValidPassword() {
        return properties.getProperty("valid.password");
    }
}
