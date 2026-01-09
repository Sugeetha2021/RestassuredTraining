package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class ImplicitWaitExample {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Apply Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open the target URL
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testLoginWithImplicitWait() {
        // Locate and input username
        WebElement usernameField = driver.findElement(By.id("user-name"));
        usernameField.sendKeys("standard_user");

        // Locate and input password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");

        // Locate and click the login button
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // Verify successful login by checking if the products page is displayed
        WebElement productTitle = driver.findElement(By.className("title"));
        Assert.assertTrue(productTitle.isDisplayed(), "Login failed!");
        System.out.println("✅ Successfully logged in!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit(); // Close the browser
    }
}

