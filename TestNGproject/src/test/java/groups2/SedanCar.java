package groups2;

import org.testng.annotations.Test;

// Run ALL
public class SedanCar {

    @Test(groups={"SmokeTest"})
    public void WebLoginSedanCar() {
        System.out.println("Web Login Sedan Car");
    }

    @Test(groups={"FunctionalTest", "SmokeTest"})
    public void MobileLoginSedanCar() {
        System.out.println("Mobile Login Sedan Car");
    }

    @Test(groups={"FunctionalTest"})
    public void APILoginSedanCar() {
        System.out.println("API Login Sedan Car");
    }
}