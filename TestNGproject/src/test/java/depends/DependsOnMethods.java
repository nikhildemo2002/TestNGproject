package depends;

import org.testng.annotations.Test;

public class DependsOnMethods {

    @Test
    public void KeyStart() {
        System.out.println("Car started using Key");
    }

    @Test
    public void RemoteStart() {
        System.out.println("Car started using Remote");
    }

    @Test(dependsOnMethods = {"KeyStart", "RemoteStart"})
    public void EngineCheck() {
        System.out.println("Engine Check complete after Key and Remote start");
    }
}