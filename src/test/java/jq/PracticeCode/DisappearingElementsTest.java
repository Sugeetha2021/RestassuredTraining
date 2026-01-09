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
import java.util.List;

public class DisappearingElementsTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/disappearing_elements");
    }

    @Test
    public void testDisappearingElements() {
        // Get the list of menu items
        List<WebElement> menuItems = driver.findElements(By.tagName("a"));

        // Print menu item texts
        System.out.println("Menu items present:");
        for (WebElement item : menuItems) {
            System.out.println("✅ " + item.getText());
        }

        // Check if at least one element is found
        Assert.assertTrue(menuItems.size() > 0, "No menu items found!");

        // Refresh the page and check again
        driver.navigate().refresh();
        List<WebElement> newMenuItems = driver.findElements(By.tagName("a"));

        System.out.println("Menu items after refresh:");
        for (WebElement item : newMenuItems) {
            System.out.println("✅ " + item.getText());
        }

        // Verify if elements appear/disappear
        Assert.assertNotEquals(menuItems.size(), newMenuItems.size(), "Menu items count did not change after refresh!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit(); // Close the browser
    }
}

