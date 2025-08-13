package dataDrivenFrameWork;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class Login {
	
	WebDriver driver;
	String [][] data=null;
	
	@DataProvider(name="loginData")
	public String[][] loginDataProvider() throws BiffException, IOException{
		data=getExceldata();
		return data;
		
	}

	private String[][] getExceldata() throws BiffException, IOException{
		
		String filepath=System.getProperty("user.dir")+"TestData.xls";
		FileInputStream excel=new FileInputStream(filepath);
		
		Workbook wbook=Workbook.getWorkbook(excel);
		Sheet sheet=wbook.getSheet(0);
		
		int rowCount=sheet.getRows(); // rows = 5 // 5-1=4
		int columnCount=sheet.getColumns(); // col=2
		
		String testData[][]=new String[rowCount-1][columnCount];
		//2 dime = row, colu // Excel = colu,row
		
		for(int i=1; i<rowCount; i++) // i=row
		{
			for(int j=0; j<columnCount; j++) //j=colum
			{
				testData[i-1][j]=sheet.getCell(j,i).getContents();
			}
		}
		
		return testData;
	}

		
	
	


     @BeforeSuite
     public void beforeSuite() {
    	WebDriverManager.chromedriver().setup();
    	driver=new ChromeDriver();
    	driver.manage().window().maximize();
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
         Thread.sleep(2000); // 2 seconds
         
         // password
         WebElement password=driver.findElement(By.name("password"));
         password.sendKeys(pword);
         Thread.sleep(2000); // 2 seconds
         
      // Click Button
         driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
         Thread.sleep(2000); // 2 seconds
         
     }
     
     @AfterSuite
     public void afterSuite() {
    	 driver.quit();
         
     }
     }













