package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.LoginPage;
import com.example.pages.InventoryPage;
import com.example.pages.CartPage;
import com.example.pages.components.ProductCard;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;

/**
 * Test class for cart functionality using Page Object Model
 * Demonstrates the refactored architecture with POM and Page Fragments
 */
public class CartTests extends BaseTest {
    
    @Test
    @DisplayName("Add products to cart and verify cart count")
    void testAddProductsToCart() {
        // Step 1: Create LoginPage instance and navigate to login
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open(baseUrl);
        
        // Step 2: Login with credentials to get InventoryPage
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");
        
        // Step 3: Get ProductCard instances for specific products
        ProductCard backpackCard = inventoryPage.getProductCardByName("Sauce Labs Backpack");
        ProductCard bikeLightCard = inventoryPage.getProductCardByName("Sauce Labs Bike Light");
        
        // Step 4: Add products to cart
        System.out.println("Adding Sauce Labs Backpack to cart...");
        backpackCard.addToCart();
        
        // Check cart count after first product
        int cartCountAfterFirst = inventoryPage.getCartCount();
        System.out.println("Cart count after adding Backpack: " + cartCountAfterFirst);
        
        // Small delay to ensure DOM updates
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Adding Sauce Labs Bike Light to cart...");
        bikeLightCard.addToCart();
        
        // Check cart count after second product
        int cartCountAfterSecond = inventoryPage.getCartCount();
        System.out.println("Cart count after adding Bike Light: " + cartCountAfterSecond);
        
        // Small delay to ensure DOM updates
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Step 5: Verify cart count is 2
        int cartCount = inventoryPage.getCartCount();
        System.out.println("Final cart count: " + cartCount);
        Assertions.assertEquals(2, cartCount, "Cart should contain 2 items");
        
        // Step 6: Open cart page
        CartPage cartPage = inventoryPage.openCart();
        
        // Step 7: Verify items are in cart (optional but recommended)
        Assertions.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"), 
            "Sauce Labs Backpack should be in cart");
        Assertions.assertTrue(cartPage.isItemInCart("Sauce Labs Bike Light"), 
            "Sauce Labs Bike Light should be in cart");
        
        // Verify total item count in cart
        int itemCount = cartPage.getCartItemCount();
        Assertions.assertEquals(2, itemCount, "Cart should contain exactly 2 items");
    }
}
