package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BrokenImagesTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/broken_images");
    }

    @Test
    public void testBrokenImages() {
        // Get all images on the page
        List<WebElement> images = driver.findElements(By.tagName("img"));
        int brokenImageCount = 0;

        for (WebElement img : images) {
            String imageUrl = img.getAttribute("src");
            if (imageUrl != null && !imageUrl.isEmpty()) {
                if (isImageBroken(imageUrl)) {
                    System.out.println("❌ Broken Image: " + imageUrl);
                    brokenImageCount++;
                } else {
                    System.out.println("✅ Working Image: " + imageUrl);
                }
            }
        }

        // Assert that at least one broken image is found (expected in this test)
        Assert.assertTrue(brokenImageCount > 0, "No broken images found, but they are expected on this page.");
    }

    public boolean isImageBroken(String imageUrl) {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            int responseCode = connection.getResponseCode();
            return (responseCode >= 400); // Broken image if response code is 400+
        } catch (IOException e) {
            return true; // Consider broken if an exception occurs
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit(); // Close the browser
    }
}
