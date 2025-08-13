package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PIMPageObjects {

    public static WebElement pimMenu(WebDriver driver) {
        return driver.findElement(By.xpath("//span[text()='PIM']"));
    }

    public static WebElement addEmployeeButton(WebDriver driver) {
        return driver.findElement(By.xpath("//button[text()='Add']"));
    }

    public static WebElement firstName(WebDriver driver) {
        return driver.findElement(By.name("firstName"));
    }

    public static WebElement middleName(WebDriver driver) {
        return driver.findElement(By.name("middleName"));
    }

    public static WebElement lastName(WebDriver driver) {
        return driver.findElement(By.name("lastName"));
    }

    public static WebElement employeeId(WebDriver driver) {
        return driver.findElement(By.xpath("//label[text()='Employee Id']/../following-sibling::div/input"));
    }

    public static WebElement createLoginCheckbox(WebDriver driver) {
        return driver.findElement(By.xpath("//span[contains(text(),'Create Login Details')]"));
    }

    public static WebElement username(WebDriver driver) {
        return driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"));
    }

    public static WebElement password(WebDriver driver) {
        return driver.findElement(By.xpath("//label[text()='Password']/../following-sibling::div/input"));
    }

    public static WebElement confirmPassword(WebDriver driver) {
        return driver.findElement(By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input"));
    }

    public static WebElement saveButton(WebDriver driver) {
        return driver.findElement(By.xpath("//button[@type='submit']"));
    }
}