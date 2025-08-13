package group;

import org.testng.annotations.Test;

public class Group1 {
	
	@Test(groups="Regression Testing")
	public void method1() {
		System.out.println("Method 1");
	}
	
	@Test
	public void method2() {
		System.out.println("Method 2");
	}
	
	@Test(groups="Regression Testing")
	public void method3() {
		System.out.println("Method 3");
	}
	
	@Test
	public void method4() {
		System.out.println("Method 4");
	}

}
