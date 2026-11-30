package com.salesforce.qa.tests;

import com.salesforce.qa.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ValidLoginTest {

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

    @Test(priority = 1, description = "Verify that valid login initiates authentication and navigates away from login page")
    public void testValidLoginSubmission() {
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page elements were not loaded successfully.");

        loginPage.doLogin("automation_qa_user@example.com", "SecurePassword123!", true);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        boolean navigated = wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(baseUrl)));
        Assert.assertTrue(navigated, "Application did not navigate upon valid login submission.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

