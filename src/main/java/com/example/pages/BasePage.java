package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Generic base page class for all page objects
 * Provides common helper methods for element interactions
 * @param <T> The specific page type for method chaining
 */
public class BasePage<T> {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    /**
     * Constructor for BasePage
     * @param driver WebDriver instance
     * @param wait WebDriverWait instance
     */
    public BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    
    /**
     * Wait for element to be visible and return it
     * @param locator Element locator
     * @return WebElement
     */
    protected WebElement el(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Type text into an element
     * @param locator Element locator
     * @param text Text to type
     */
    protected void type(By locator, String text) {
        WebElement element = el(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    /**
     * Click on an element with scroll to view and JavaScript fallback
     * @param locator Element locator
     */
    protected void click(By locator) {
        WebElement element = el(locator);
        
        // Scroll element into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        
        try {
            // Try regular click first
            element.click();
        } catch (Exception e) {
            // Fallback to JavaScript click if regular click fails
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
    
    /**
     * Wait until URL contains the specified text
     * @param partialUrl Partial URL text to wait for
     */
    protected void waitUrlContains(String partialUrl) {
        wait.until(ExpectedConditions.urlContains(partialUrl));
    }
    
    /**
     * Get current page URL
     * @return Current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Get current page title
     * @return Current page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
}


