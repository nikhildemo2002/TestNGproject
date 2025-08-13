package group;

import org.testng.annotations.Test;

public class BrandedBikes {

    @Test(groups = {"BrandedBikes"})
    public void yamaha() {
        System.out.println("Yamaha Bike Test");
    }

    @Test
    public void honda() {
        System.out.println("Honda Bike Test");
    }

    @Test(groups = {"BrandedBikes"})
    public void ducati() {
        System.out.println("Ducati Bike Test");
    }

    @Test
    public void bmw() {
        System.out.println("BMW Bike Test");
    }
}