package cycling;

import transport.Vehicle;

public class Bicycle extends Vehicle {
    public void showDetails() {
        System.out.println("Vehicle type: " + type);
        displayType();
    }
}