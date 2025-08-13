package dataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	
	String [][]data= {
			           {"Admin","admin123"},
			           {"Admin1","admin123"},
			           {"Admin","admin"},
			           {"Admin1","admin"},
	                 };
	@DataProvider(name="loginData")
	public String[][] loginDataProvider()
	{
        return data;
    }
	
	@Test(dataProvider="loginData")
	public void loginApplication(String uName,String pword) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// user name
		WebElement userName=driver.findElement(By.name("username"));
		userName.sendKeys(uName);
		Thread.sleep(2000);
		
		// Password
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys(pword);
		Thread.sleep(2000);
		
		// click Button
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		Thread.sleep(2000);
		driver.quit();
   }
}