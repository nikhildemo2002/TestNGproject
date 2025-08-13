package parallel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class ParallelTesting1 {
	
	 @Test(threadPoolSize = 3, invocationCount = 2)
	    // Run | Debug
	    public void openAmazon() {
	        System.out.println("OpeningAmazon : " + Thread.currentThread().getId());
	        
	       WebDriver driver = new ChromeDriver();
	       driver.get("https://www.amazon.in");
	       try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	       driver.quit();
 
	    }
	 
	 @Test
	 public void method2() {
	     System.out.println("Opening Maven Repository : " + Thread.currentThread().getId());

	     WebDriver driver = new EdgeDriver ();
	     driver.get("https://mvnrepository.com/");

	     try {
	         Thread.sleep(3000); 
	     } catch (InterruptedException e) {
	         e.printStackTrace();
	     }

	     driver.quit();
	 }
	 
	 
	 
	 

}
