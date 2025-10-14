package com.example.pages;

import com.example.pages.components.ProductCard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for the Inventory page
 * Handles inventory functionality and product interactions
 */
public class InventoryPage extends BasePage<InventoryPage> {
    
    // Locators
    private static final By CART_BADGE = By.cssSelector("#shopping_cart_container .shopping_cart_badge");
    private static final By CART_ICON = By.cssSelector("#shopping_cart_container");
    
    /**
     * Constructor for InventoryPage
     * @param driver WebDriver instance
     * @param wait WebDriverWait instance
     */
    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
    
    /**
     * Get the current cart count from the cart badge
     * @return Cart count as integer
     */
    public int getCartCount() {
        try {
            WebElement cartBadge = el(CART_BADGE);
            String countText = cartBadge.getText();
            System.out.println("Cart badge text: '" + countText + "'");
            return Integer.parseInt(countText);
        } catch (Exception e) {
            // If cart badge is not visible or doesn't exist, return 0
            System.out.println("Cart badge not found or error: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Click on the cart icon to open the cart page
     * @return CartPage instance
     */
    public CartPage openCart() {
        click(CART_ICON);
        return new CartPage(driver, wait);
    }
    
    /**
     * Get a ProductCard component by product name
     * @param productName Name of the product to find
     * @return ProductCard instance
     */
    public ProductCard getProductCardByName(String productName) {
        // Find the product card element by product name
        By productCardLocator = By.xpath("//div[contains(@class,'inventory_item') and .//div[contains(@class,'inventory_item_name') and text()=\"" + productName + "\"]]");
        WebElement productCardElement = el(productCardLocator);
        
        // Return new ProductCard instance with the found element and driver
        return new ProductCard(productCardElement, driver);
    }
}
