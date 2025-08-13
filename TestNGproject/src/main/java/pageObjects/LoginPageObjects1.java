package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPageObjects1 {
	// UserName, Password, Button
	
	@FindBy(how=How.NAME, using="username")
	public static WebElement userName;
	
	@FindBy(name="password")
	public static WebElement password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	public static WebElement LoginButton;
	
	     //public WebElement userName(WebDriver driver)  - without static keyword
//	     public static WebElement userName1(WebDriver driver) {
//	    	 return driver.findElement(By.name("username"));
//	     }
	     
//	     public  static WebElement password(WebDriver driver) {
//    	 return driver.findElement(By.name("password"));
//	    	 
//	     }
	     
//	     public static WebElement loginButton(WebDriver driver) {
//	    	 return.driver.findElement(By.xpath("//*[@id='app']/div/div[1]/div[1]/div[2]/div[2]/div[1]/form/div[3]/button"));
	    	 
//	     }
	     
	     

}
