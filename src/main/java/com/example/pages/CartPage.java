package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

/**
 * Page Object for the Cart page
 * Handles cart functionality and item management
 */
public class CartPage extends BasePage<CartPage> {
    
    // Locators
    private static final By CART_ITEMS = By.cssSelector(".cart_item");
    private static final By CART_ITEM_NAME = By.cssSelector(".inventory_item_name");
    private static final By REMOVE_BUTTON = By.cssSelector("button.cart_button");
    private static final By CONTINUE_SHOPPING_BUTTON = By.id("continue-shopping");
    private static final By CHECKOUT_BUTTON = By.id("checkout");
    
    /**
     * Constructor for CartPage
     * @param driver WebDriver instance
     * @param wait WebDriverWait instance
     */
    public CartPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
    
    /**
     * Get the number of items in the cart
     * @return Number of cart items
     */
    public int getCartItemCount() {
        List<WebElement> cartItems = driver.findElements(CART_ITEMS);
        return cartItems.size();
    }
    
    /**
     * Get the names of all items in the cart
     * @return List of item names
     */
    public List<String> getCartItemNames() {
        List<WebElement> nameElements = driver.findElements(CART_ITEM_NAME);
        return nameElements.stream()
                .map(WebElement::getText)
                .collect(java.util.stream.Collectors.toList());
    }
    
    /**
     * Check if a specific item is in the cart
     * @param itemName Name of the item to check
     * @return true if item is in cart, false otherwise
     */
    public boolean isItemInCart(String itemName) {
        List<String> itemNames = getCartItemNames();
        return itemNames.contains(itemName);
    }
    
    /**
     * Remove an item from the cart by name
     * @param itemName Name of the item to remove
     */
    public void removeItemFromCart(String itemName) {
        // Find the cart item containing the specified name
        By itemLocator = By.xpath("//div[contains(@class,'cart_item') and .//div[contains(@class,'inventory_item_name') and text()='" + itemName + "']");
        WebElement cartItem = el(itemLocator);
        
        // Find and click the remove button within that item
        WebElement removeButton = cartItem.findElement(REMOVE_BUTTON);
        removeButton.click();
    }
    
    /**
     * Click continue shopping button
     * @return InventoryPage instance
     */
    public InventoryPage continueShopping() {
        click(CONTINUE_SHOPPING_BUTTON);
        waitUrlContains("inventory");
        return new InventoryPage(driver, wait);
    }
    
    /**
     * Click checkout button
     * @return CheckoutPage instance (if implemented)
     */
    public void proceedToCheckout() {
        click(CHECKOUT_BUTTON);
        // Note: CheckoutPage would be implemented if needed
    }
}
