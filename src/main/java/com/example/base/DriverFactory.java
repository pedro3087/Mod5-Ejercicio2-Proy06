package com.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

/**
 * Factory class for creating WebDriver instances
 * Uses Selenium Manager for automatic driver management
 */
public class DriverFactory {
    
    /**
     * Creates a WebDriver instance based on system properties
     * @return WebDriver instance
     */
    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        
        WebDriver driver;
        
        switch (browser) {
            case "firefox":
                driver = createFirefoxDriver(headless);
                break;
            case "edge":
                driver = createEdgeDriver(headless);
                break;
            default:
                driver = createChromeDriver(headless);
                break;
        }
        
        // Configure common settings
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        
        return driver;
    }
    
    /**
     * Creates a Chrome WebDriver instance
     * @param headless Whether to run in headless mode
     * @return ChromeDriver instance
     */
    private static WebDriver createChromeDriver(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        // Additional Chrome options for stability
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-password-manager");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");
        
        return new ChromeDriver(options);
    }
    
    /**
     * Creates a Firefox WebDriver instance
     * @param headless Whether to run in headless mode
     * @return FirefoxDriver instance
     */
    private static WebDriver createFirefoxDriver(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        // Additional Firefox options for stability
        options.addPreference("dom.disable_beforeunload", true);
        options.addPreference("dom.popup_maximum", 0);
        options.addPreference("signon.rememberSignons", false);
        options.addPreference("signon.autofillForms", false);
        
        return new FirefoxDriver(options);
    }
    
    /**
     * Creates an Edge WebDriver instance
     * @param headless Whether to run in headless mode
     * @return EdgeDriver instance
     */
    private static WebDriver createEdgeDriver(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        // Additional Edge options for stability
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-password-manager");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");
        
        return new EdgeDriver(options);
    }
}


