package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {
	
	public void onTestStart(ITestResult tr)
	{
		System.out.println("Test Started...");
	}
	
	public void onTestSuccess(ITestResult tr)
	{
		System.out.println("Test Success...");
	}
	
	public void onTestFailure(ITestResult tr)
	{
		System.out.println("Test Failure...");
	}
	
	public void onTestSkipped(ITestResult tr)
	{
		System.out.println("Test Skipped...");
	}
	
	
	
	

}
