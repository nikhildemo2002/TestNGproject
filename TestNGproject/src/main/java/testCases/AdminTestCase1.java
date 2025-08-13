package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.AdminPageObjects;
import pageObjects.AdminPageObjects1;
import pageObjects.LoginPageObjects1;

public class AdminTestCase1 {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Login steps
        PageFactory.initElements(driver, LoginPageObjects1.class);
        LoginPageObjects1.userName.sendKeys("Admin");
        LoginPageObjects1.password.sendKeys("admin123");
        LoginPageObjects1.LoginButton.click();

        // Navigate to Admin > Job > Job Titles
        PageFactory.initElements(driver, AdminPageObjects.class);
        AdminPageObjects1.adminTab.click();
        AdminPageObjects1.jobDropdown.click();
        AdminPageObjects1.jobTitlesOption.click();
        
        // Click on first job title card (if needed to view/edit details)
        AdminPageObjects1.firstJobTitleCard.click();

        // Close the browser
        driver.quit();
    }
}