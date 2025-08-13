package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPageObjects {

   

	public static WebElement adminMenu(WebDriver driver) {
        return driver.findElement(By.xpath("//span[text()='Admin']"));
    }

    public static WebElement jobMenu(WebDriver driver) {
        return driver.findElement(By.xpath("//span[text()='Job']"));
    }

    public static WebElement jobTitles(WebDriver driver) {
        return driver.findElement(By.xpath("//a[contains(@href,'jobTitle')]"));
    }

    public static WebElement addJobTitle(WebDriver driver) {
        return driver.findElement(By.xpath("//button[text()=' Add ']"));
    }

    public static WebElement jobTitleField(WebDriver driver) {
        return driver.findElement(By.xpath("//input[@placeholder='Job Title']"));
    }

    public static WebElement jobDescriptionField(WebDriver driver) {
        return driver.findElement(By.xpath("//textarea[@placeholder='Type description here']"));
    }

    public static WebElement saveButton(WebDriver driver) {
        return driver.findElement(By.xpath("//button[@type='submit']"));
    }

    public static WebElement payGrades(WebDriver driver) {
        return driver.findElement(By.xpath("//a[contains(@href,'payGrades')]"));
    }

    public static WebElement addPayGrade(WebDriver driver) {
        return driver.findElement(By.xpath("//button[text()=' Add ']"));
    }

    public static WebElement payGradeName(WebDriver driver) {
        return driver.findElement(By.xpath("//input[@placeholder='Name']"));
    }
}