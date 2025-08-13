package screenShot1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoTest extends BaseTest{
	
	@Test
	public void launchApp() {
		driver.get("https://testautomationpractice.blogspot.com/");
		Assert.assertTrue(false);
	}

}
