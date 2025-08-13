package dataDrivenFrameWork;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class Login1 {

    WebDriver driver;

    @Test(dataProvider = "loginData")
    public void loginApp(String uname, String pword) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.phptravels.net/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Enter username
        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys(uname);
        Thread.sleep(2000);

        // Enter password
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(pword);
        Thread.sleep(2000);

        // Click login
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(5000);

        driver.quit();
    }

    @DataProvider(name = "loginData")
    public String[][] loginDataProvider() throws BiffException, IOException {
        return getExcelData();
    }

    private String[][] getExcelData() throws BiffException, IOException {
        String filepath = System.getProperty("user.dir") + "/TestData1.xls";
        FileInputStream file = new FileInputStream(filepath);
        Workbook workbook = Workbook.getWorkbook(file);
        Sheet sheet = workbook.getSheet(0);

        int rows = sheet.getRows();
        int cols = sheet.getColumns();

        String[][] testData = new String[rows - 1][cols];

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                testData[i - 1][j] = sheet.getCell(j, i).getContents();
            }
        }

        return testData;
    }
}