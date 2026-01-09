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
import java.nio.file.Paths;

public class FileUploadTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/upload");
    }

    @Test
    public void testFileUpload() {
        // Path of the file to upload (update with an actual file path)
        String filePath = Paths.get(System.getProperty("user.dir"), "sample.txt").toString();

        // Locate file input field and send the file path
        WebElement uploadElement = driver.findElement(By.id("file-upload"));
        uploadElement.sendKeys(filePath);

        // Click the Upload button
        driver.findElement(By.id("file-submit")).click();

        // Verify successful upload message
        WebElement uploadedFile = driver.findElement(By.id("uploaded-files"));
        Assert.assertEquals(uploadedFile.getText(), "sample.txt", "File upload failed!");
    }

    @AfterClass
    public void tearDown() {
        // Close the browser
        driver.quit();
    }
}

