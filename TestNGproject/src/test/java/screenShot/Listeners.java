package screenShot;

import java.io.IOException;
 
import org.testng.ITestListener;
import org.testng.ITestResult;


public class Listeners extends testUtils implements ITestListener {

    public void onTestStart(ITestResult tr) {
        System.out.println("Test Started...");
    }

    public void onTestSuccess(ITestResult tr) {
        System.out.println("Test Succeeded...");
    }

    public void onTestFailure(ITestResult tr) {
        System.out.println("Testcase failed - take screenshot");
        try {
            getScreenshot();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult tr) {
        System.out.println("Test Skipped...");
    }

}