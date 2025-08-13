package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPageObjects;

public class LoginTestCase {

    @Test
    public void login() {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        LoginPageObjects login = new LoginPageObjects();
        login.userName(driver).sendKeys("Admin");
        login.password(driver).sendKeys("admin123");
        login.loginButton(driver).click();
        
        LoginPageObjects.userName(driver).sendKeys("Admin");
        LoginPageObjects.password(driver).sendKeys("admin123");
        LoginPageObjects.loginButton(driver).click();
        
        // user name
        WebElement userName=driver.findElement(By.name("username"));
        userName.sendKeys("Admin");
        
        // password
        WebElement password=driver.findElement(By.name("password"));
        userName.sendKeys("admin123");
        
        // Click Button
        driver.findElement(By.xpath("//*[@id='app']/div[1]/div/div[1]/div[1]/div[2]/div[2]/form/div[3]/button")).click();
        
        
        
        
        
        


      
    }
}