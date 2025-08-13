package testAnnotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

// Run ALL
public class TestNGannotations {

    @Test
    public void test1() {
        System.out.println("Test case 1");
    }

    @Test
    public void test2() {
        System.out.println("Test case 2");
    }

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("This will execute Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("This will execute Before Test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("This will execute Before Class");
    }
    
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("This will execute Before Method");
    }
    
    @AfterMethod
    public void afterMethod() {
        System.out.println("This will execute After Method");
    }
    

    @AfterClass
    public void afterClass() {
        System.out.println("This will execute After Class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("This will execute After Test");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("This will execute After Suite");
    }
}