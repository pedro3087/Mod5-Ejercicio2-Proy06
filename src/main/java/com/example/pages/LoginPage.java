package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for the Login page
 * Handles login functionality and navigation
 */
public class LoginPage extends BasePage<LoginPage> {
    
    // Locators
    private static final By USERNAME_FIELD = By.id("user-name");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    
    /**
     * Constructor for LoginPage
     * @param driver WebDriver instance
     * @param wait WebDriverWait instance
     */
    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
    
    /**
     * Navigate to the login page
     * @param baseUrl Base URL of the application
     * @return LoginPage instance for method chaining
     */
    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        return this;
    }
    
    /**
     * Perform login with username and password
     * @param username Username to login with
     * @param password Password to login with
     * @return InventoryPage instance after successful login
     */
    public InventoryPage login(String username, String password) {
        // Enter username
        type(USERNAME_FIELD, username);
        
        // Enter password
        type(PASSWORD_FIELD, password);
        
        // Click login button
        click(LOGIN_BUTTON);
        
        // Wait for navigation to inventory page
        waitUrlContains("inventory");
        
        // Return new InventoryPage instance
        return new InventoryPage(driver, wait);
    }
}


