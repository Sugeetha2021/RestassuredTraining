package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ContextMenuTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/context_menu");
    }

    @Test
    public void testContextMenu() {
        // Locate the context menu box
        WebElement contextBox = driver.findElement(By.id("hot-spot"));
        
         
       
        // Perform right-click action
        Actions actions = new Actions(driver);
        actions.contextClick(contextBox).perform();

        // Handle the alert that appears
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);

        // Verify the alert message
        Assert.assertEquals(alertText, "You selected a context menu", "Alert text did not match!");

        // Accept (close) the alert
        alert.accept();
    }

    @AfterClass
    public void tearDown() {
        driver.quit(); // Close the browser
    }
}

