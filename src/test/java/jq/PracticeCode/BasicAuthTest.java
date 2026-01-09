package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BasicAuthTest {
    WebDriver driver;
    String username = "admin";
    String password = "admin";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testBasicAuth() {
        // Construct the URL with authentication
        String authUrl = "https://" + username + ":" + password + "@the-internet.herokuapp.com/basic_auth";

        // Open the authentication URL
        driver.get(authUrl);

        // Verify success message
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Congratulations! You must have the proper credentials."), 
                "Authentication failed!");
    }

    @AfterClass
    public void tearDown() {
        // Close the browser
        driver.quit();
    }
}

