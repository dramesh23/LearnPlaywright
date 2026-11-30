package com.salesforce.qa.tests;

import com.salesforce.qa.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class InvalidLoginTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private final String baseUrl = "https://login.salesforce.com/?locale=in";

    @BeforeMethod
    public void setUp() {
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            driver = new ChromeDriver(options);
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get(baseUrl);
            loginPage = new LoginPage(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize WebDriver: " + e.getMessage(), e);
        }
    }

    @Test(priority = 1, description = "Verify error message appears when submitting invalid credentials")
    public void testInvalidLoginShowsErrorMessage() {
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page elements were not loaded successfully.");

        loginPage.doLogin("invalid.user@nonexistentcompany.com", "WrongPassword123", false);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message container was not displayed.");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(
            errorText.contains("Please check your username and password") || errorText.length() > 0,
            "Expected validation error message was not returned. Actual: " + errorText
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

