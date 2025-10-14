package com.example.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base test class for all test classes
 * Provides WebDriver and WebDriverWait setup
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;
    
    @BeforeEach
    public void setUp() {
        // Initialize WebDriver using DriverFactory
        driver = DriverFactory.createDriver();
        
        // Initialize WebDriverWait with 10 seconds timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Read baseUrl from system properties
        baseUrl = System.getProperty("baseUrl", "https://www.saucedemo.com/");
    }
    
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

