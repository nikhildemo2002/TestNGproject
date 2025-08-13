package parameter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParaDemo {

    @Parameters("value1")
    @Test
    public void method1(String name) {
        System.out.println("Method One : " + name);
    }

    @Parameters("value2")
    @Test
    public void method2(String name) {
        System.out.println("Method Two : " + name);
    }
}