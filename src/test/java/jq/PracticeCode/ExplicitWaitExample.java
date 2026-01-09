package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class ExplicitWaitExample {
    WebDriver driver;
    WebDriverWait wait; // Declare explicit wait

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Set up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Initialize Explicit Wait (waits up to 10 seconds)
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open the SauceDemo login page
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testLoginWithExplicitWait() {
        // Wait until the username field is visible and input username
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        usernameField.sendKeys("standard_user");

        // Wait until the password field is visible and input password
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        passwordField.sendKeys("secret_sauce");

        // Wait until the login button is clickable and click it
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
        loginButton.click();

        // Wait until the product title is visible (verifying successful login)
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        Assert.assertTrue(productTitle.isDisplayed(), "Login failed!");

        System.out.println("✅ Successfully logged in!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit(); // Close the browser
    }
}

