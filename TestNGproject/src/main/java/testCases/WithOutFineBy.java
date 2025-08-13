package testCases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WithOutFineBy {
	
	//without FindBy annotations - we need id or name
	public static WebElement username;
	public static WebElement password;
	
	@Test
	public void login() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		PageFactory.initElements(driver,  WithOutFineBy.class);
		username.sendKeys("Admin");
		password.sendKeys("admin123");
		Thread.sleep(2000);
		
		driver.quit();
		
	}
	

}
