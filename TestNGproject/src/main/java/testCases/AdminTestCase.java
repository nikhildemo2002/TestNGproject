package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPageObjects;
import pageObjects.AdminPageObjects;

public class AdminTestCase {

    @Test
    public void adminPageFlow() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        LoginPageObjects.userName(driver).sendKeys("Admin");
        LoginPageObjects.password(driver).sendKeys("admin123");
        LoginPageObjects.loginButton(driver).click();

        // Admin > Job > Job Titles
        AdminPageObjects.adminMenu(driver).click();
        AdminPageObjects.jobMenu(driver).click();
        AdminPageObjects.jobTitles(driver).click();
        AdminPageObjects.addJobTitle(driver).click();
        AdminPageObjects.jobDescriptionField(driver).sendKeys("Responsible for creating automation frameworks");
        AdminPageObjects.saveButton(driver).click();

        // Admin > Job > Pay Grades
        AdminPageObjects.jobMenu(driver).click();
        AdminPageObjects.payGrades(driver).click();
        AdminPageObjects.addPayGrade(driver).click();
        AdminPageObjects.payGradeName(driver).sendKeys("Grade A");
        AdminPageObjects.saveButton(driver).click();

        // Close browser
        driver.quit();
    }
}