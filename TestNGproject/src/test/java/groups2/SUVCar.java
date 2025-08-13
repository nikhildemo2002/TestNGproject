package groups2;

import org.testng.annotations.Test;

// Run ALL
public class SUVCar {

    @Test(groups={"SmokeTest"})
    public void WebLoginSUVCar() {
        System.out.println("Web Login SUV Car");
    }

    @Test(groups={"FunctionalTest", "SmokeTest"})
    public void MobileLoginSUVCar() {
        System.out.println("Mobile Login SUV Car");
    }

    @Test(groups={"FunctionalTest"})
    public void APILoginSUVCar() {
        System.out.println("API Login SUV Car");
    }
}