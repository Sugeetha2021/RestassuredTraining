package jq.PracticeCode;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DropdownTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up the ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    @Test
    public void testDropdownSelection() {
        // Locate the dropdown element
        WebElement dropdownElement = driver.findElement(By.id("dropdown"));

        // Create Select class instance
        Select dropdown = new Select(dropdownElement);

        // Select by visible text
      dropdown.selectByVisibleText("Option 1");

        // Verify if "Option 1" is selected
        String selectedOption = dropdown.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 1", "Option 1 selection failed!");

        // Select by value
        dropdown.selectByValue("2");

        // Verify if "Option 2" is selected
        selectedOption = dropdown.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 2", "Option 2 selection failed!");
        
        // Select by index
        dropdown.selectByIndex(2);

        // Verify if "Option 2" is selected
        selectedOption = dropdown.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 2", "Option 2 selection failed!");
    }

    @AfterClass
    public void tearDown() {
        // Close the browser
        driver.quit();
    }
}

