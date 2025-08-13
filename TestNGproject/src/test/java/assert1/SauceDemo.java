package assert1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SauceDemo {

    @Test
    public void testLoginSauceDemo() throws InterruptedException {
        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        SoftAssert soft = new SoftAssert();

        String expectedTitle = "Swag Labs";

        driver.get("https://www.saucedemo.com/");

        // Login steps
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        String actualTitle = driver.getTitle();
        soft.assertEquals(actualTitle, expectedTitle); // true or false

        System.out.println("SoftAssert for SauceDemo executed");

        soft.assertAll();

        driver.quit();
    }
    
        @Test
        public void testHard() throws InterruptedException {
    	
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
    	
    	Assertion hard=new Assertion();
    	
    	String exceptedTitle = "Swag Labs";
    	
    	driver.get("https://www.saucedemo.com/");
    	
    	driver.findElement(By.id("user-name")).sendKeys("standard_user");
    	driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        
        String actualTitle = driver.getTitle();
        
       hard.assertEquals(actualTitle, exceptedTitle); // true or False
       
       System.out.println("HardAssert Displayed");
        
       }
        

    
}


