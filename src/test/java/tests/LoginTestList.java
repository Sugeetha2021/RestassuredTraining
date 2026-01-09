package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTestList extends BaseTest {

    @Test
    public void validLoginTest() {
        driver.get("https://example.com");
        Assert.assertTrue(true);
    }

    @Test
    public void invalidLoginTest() {
        Assert.fail("Intentional Failure");
    }
}
