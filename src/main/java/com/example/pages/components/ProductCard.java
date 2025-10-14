package com.example.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Fragment for Product Card component
 * Encapsulates functionality for individual product cards
 * Does not inherit from BasePage as it operates on a specific WebElement
 */
public class ProductCard {
    
    private WebElement rootElement;
    private WebDriver driver;
    
    // Locators relative to the product card root element
    private static final By ADD_TO_CART_BUTTON = By.xpath(".//button[contains(@class,'btn_inventory') and contains(text(),'Add to cart')]");
    private static final By REMOVE_BUTTON = By.xpath(".//button[contains(@class,'btn_inventory') and contains(text(),'Remove')]");
    private static final By PRICE_ELEMENT = By.cssSelector(".inventory_item_price");
    private static final By NAME_ELEMENT = By.cssSelector(".inventory_item_name");
    
    /**
     * Constructor for ProductCard
     * @param rootElement The root WebElement of the product card
     * @param driver WebDriver instance for JavaScript execution
     */
    public ProductCard(WebElement rootElement, WebDriver driver) {
        this.rootElement = rootElement;
        this.driver = driver;
    }
    
    /**
     * Click the "Add to cart" button
     */
    public void addToCart() {
        WebElement addButton = rootElement.findElement(ADD_TO_CART_BUTTON);
        // Scroll element into view and click
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addButton);
        addButton.click();
    }
    
    /**
     * Click the "Remove" button
     */
    public void removeFromCart() {
        WebElement removeButton = rootElement.findElement(REMOVE_BUTTON);
        removeButton.click();
    }
    
    /**
     * Get the price of the product
     * @return Product price as String
     */
    public String getPrice() {
        WebElement priceElement = rootElement.findElement(PRICE_ELEMENT);
        return priceElement.getText();
    }
    
    /**
     * Get the name of the product
     * @return Product name as String
     */
    public String getName() {
        WebElement nameElement = rootElement.findElement(NAME_ELEMENT);
        return nameElement.getText();
    }
}
