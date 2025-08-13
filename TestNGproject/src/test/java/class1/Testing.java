package class1;

import org.testng.annotations.Test;

public class Testing {
	
	@Test
	public void method1() {
		System.out.println("Method 1");
	}
	
	@Test(priority=-3)
	public void method2() {
		System.out.println("Method 2");
	}
	
	@Test(priority=-1)
	public void method3() {
		System.out.println("Method 3");
	}
	
	@Test(priority=-4)
	public void method4() {
		System.out.println("Method 4");
	}

	@Test
	public void method5() {
		System.out.println("Method 5");
	}
	
	@Test
	public void method6() {
		System.out.println("Method 6");
	}
	
	@Test(priority=-2)
	public void method7() {
		System.out.println("Method 7");
	}
	
	@Test
	public void method8() {
		System.out.println("Method 8");
	}
	
	
	
	
	
}
