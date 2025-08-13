package depends;

import org.testng.annotations.Test;

// Run ALL
public class DependsOnMethod {

    @Test
    // Run | Debug
    public void XUVcars1() {
        System.out.println("XUVcars1");
    }

    @Test(dependsOnMethods = "Sedancars3")
    // Run | Debug
    public void Racecars2() {
        System.out.println("Racecars2");
    }

    @Test
    // Run | Debug
    public void Sedancars3() {
        System.out.println("Sedancars3");
    }
}