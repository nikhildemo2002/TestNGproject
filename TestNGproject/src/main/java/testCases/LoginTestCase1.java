package testCases;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPageObjects1;

public class LoginTestCase1 {
	
	@Test
	public void login() {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		PageFactory.initElements(driver, LoginPageObjects1.class);
		LoginPageObjects1.userName.sendKeys("Admin");
		LoginPageObjects1.password.sendKeys("admin123");
		LoginPageObjects1.LoginButton.click();
		
		
		
	}

}
