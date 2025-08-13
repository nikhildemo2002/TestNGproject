package screenShot;

import org.testng.Assert;
import org.testng.annotations.Test;

// Run ALL
public class DemoTest extends BaseTest {

    @Test
    // Run | Debug
    public void launchApp() {
        driver.get("https://testautomationpractice.blogspot.com/");
        Assert.assertTrue(false); // This will cause the test to fail deliberately
    }
}