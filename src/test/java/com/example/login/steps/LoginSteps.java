package com.example.login.steps;

import com.example.login.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Step definitions for login feature
 * Implements all steps defined in login.feature
 */
public class LoginSteps {
    
    private WebDriver driver;
    
    // Locators
    private static final By USERNAME_FIELD = By.id("username");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By FLASH_MESSAGE = By.id("flash");
    
    // Test data
    private static final String LOGIN_URL = "https://the-internet.herokuapp.com/login";
    private static final String SCREENSHOTS_DIR = "target/screenshots";
    
    /**
     * Initialize WebDriver before each scenario
     */
    @Before
    public void setUp() {
        DriverFactory.init();
        driver = DriverFactory.getDriver();
        
        // Create screenshots directory if it doesn't exist
        createScreenshotsDirectory();
    }
    
    /**
     * Clean up after each scenario
     * Takes screenshot if scenario failed
     */
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            takeScreenshot(scenario);
        }
        
        // Close WebDriver
        DriverFactory.closeDriver();
    }
    
    /**
     * Navigate to the login page
     * Background step that runs before each scenario
     */
    @Given("estoy en la página de login")
    public void estoy_en_la_pagina_de_login() {
        driver = DriverFactory.getDriver();
        driver.get(LOGIN_URL);
        
        // Verify we're on the correct page
        Assertions.assertThat(driver.getCurrentUrl())
                .as("Should be on login page")
                .isEqualTo(LOGIN_URL);
        
        // Verify login form elements are present
        Assertions.assertThat(driver.findElement(USERNAME_FIELD).isDisplayed())
                .as("Username field should be visible")
                .isTrue();
        
        Assertions.assertThat(driver.findElement(PASSWORD_FIELD).isDisplayed())
                .as("Password field should be visible")
                .isTrue();
        
        Assertions.assertThat(driver.findElement(LOGIN_BUTTON).isDisplayed())
                .as("Login button should be visible")
                .isTrue();
    }
    
    /**
     * Enter username and password
     * @param user Username to enter
     * @param pass Password to enter
     */
    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingreso_el_usuario_y_la_contrasena(String user, String pass) {
        // Clear and enter username
        WebElement usernameField = driver.findElement(USERNAME_FIELD);
        usernameField.clear();
        if (user != null && !user.isEmpty()) {
            usernameField.sendKeys(user);
        }
        
        // Clear and enter password
        WebElement passwordField = driver.findElement(PASSWORD_FIELD);
        passwordField.clear();
        if (pass != null && !pass.isEmpty()) {
            passwordField.sendKeys(pass);
        }
    }
    
    /**
     * Click the login button
     */
    @And("presiono el botón de login")
    public void presiono_el_boton_de_login() {
        WebElement loginButton = driver.findElement(LOGIN_BUTTON);
        Assertions.assertThat(loginButton.isEnabled())
                .as("Login button should be enabled")
                .isTrue();
        
        loginButton.click();
        
        // Wait for page to load after login attempt
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Verify the expected message is displayed
     * @param expected Expected message text
     */
    @Then("debería ver el mensaje {string}")
    public void deberia_ver_el_mensaje(String expected) {
        // Wait for flash message to appear
        WebElement flashMessage = driver.findElement(FLASH_MESSAGE);
        
        // Verify flash message is displayed
        Assertions.assertThat(flashMessage.isDisplayed())
                .as("Flash message should be visible")
                .isTrue();
        
        // Get the actual message text (remove close button text if present)
        String actualMessage = flashMessage.getText().trim();
        
        // Remove the "×" close button text if present
        if (actualMessage.endsWith("×")) {
            actualMessage = actualMessage.substring(0, actualMessage.length() - 1).trim();
        }
        
        
        // Verify the message contains the expected text
        Assertions.assertThat(actualMessage)
                .as("Flash message should contain expected text")
                .contains(expected);
    }
    
    /**
     * Additional helper method to get current page URL
     * Useful for debugging
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Additional helper method to get page title
     * Useful for debugging
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Create screenshots directory if it doesn't exist
     */
    private void createScreenshotsDirectory() {
        try {
            Path screenshotsPath = Paths.get(SCREENSHOTS_DIR);
            if (!Files.exists(screenshotsPath)) {
                Files.createDirectories(screenshotsPath);
            }
        } catch (IOException e) {
            System.err.println("Failed to create screenshots directory: " + e.getMessage());
        }
    }
    
    /**
     * Take screenshot and attach to scenario
     * @param scenario Current scenario
     */
    private void takeScreenshot(Scenario scenario) {
        try {
            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            
            // Generate filename with timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            String filename = String.format("%s_%s.png", scenarioName, timestamp);
            
            // Save screenshot to file
            Path screenshotPath = Paths.get(SCREENSHOTS_DIR, filename);
            Files.write(screenshotPath, screenshot);
            
            // Attach to scenario report
            scenario.attach(screenshot, "image/png", filename);
            
            System.out.println("Screenshot saved: " + screenshotPath.toAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }
}
