package groups2;

import org.testng.annotations.Test;

// Run ALL
public class HatchbackCar {

    @Test(groups={"SmokeTest"})
    public void WebLoginHatchbackCar() {
        System.out.println("Web Login Hatchback Car");
    }

    @Test(groups={"FunctionalTest", "SmokeTest"})
    public void MobileLoginHatchbackCar() {
        System.out.println("Mobile Login Hatchback Car");
    }

    @Test(groups={"FunctionalTest"})
    public void APILoginHatchbackCar() {
        System.out.println("API Login Hatchback Car");
    }
}