package parallel;

import org.testng.annotations.Test;

// Run ALL
public class ParallelTesting {

    @Test(threadPoolSize = 5, invocationCount = 4)
    // Run | Debug
    public void method1() {
        System.out.println("Method1 : " + Thread.currentThread().getId());
    }

    @Test
    // Run | Debug
    public void method2() {
        System.out.println("Method2 : " + Thread.currentThread().getId());
    }

    @Test
    // Run | Debug
    public void method3() {
        System.out.println("Method3 : " + Thread.currentThread().getId());
    }

    @Test
    // Run | Debug
    public void method4() {
        System.out.println("Method4 : " + Thread.currentThread().getId());
    }

    @Test
    // Run | Debug
    public void method5() {
        System.out.println("Method5 : " + Thread.currentThread().getId());
    }
}