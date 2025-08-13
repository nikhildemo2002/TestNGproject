package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPageObjects;
import pageObjects.PIMPageObjects;

import java.time.Duration;

public class PIMTestCase {

    @Test
    public void addEmployee() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Login
        LoginPageObjects.userName(driver).sendKeys("Admin");
        LoginPageObjects.password(driver).sendKeys("admin123");
        LoginPageObjects.loginButton(driver).click();

        // Navigate to PIM and Add Employee
        PIMPageObjects.pimMenu(driver).click();
        PIMPageObjects.addEmployeeButton(driver).click();

        PIMPageObjects.firstName(driver).sendKeys("John");
        PIMPageObjects.middleName(driver).sendKeys("Michael");
        PIMPageObjects.lastName(driver).sendKeys("Doe");
        PIMPageObjects.employeeId(driver).clear();
        PIMPageObjects.employeeId(driver).sendKeys("2025123");

        PIMPageObjects.createLoginCheckbox(driver).click();

        PIMPageObjects.username(driver).sendKeys("johnmichael");
        PIMPageObjects.password(driver).sendKeys("Pass1234@");
        PIMPageObjects.confirmPassword(driver).sendKeys("Pass1234@");

        PIMPageObjects.saveButton(driver).click();

        // You can add assertions or validations here if needed
    }
}