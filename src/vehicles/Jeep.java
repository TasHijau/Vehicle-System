package vehicles;

public class Jeep extends Vehicle implements Drivable {

    public Jeep(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed);
    }

    @Override
    public void move() {
        System.out.println(name + " is moving on land.");
    }

    @Override
    public void drive() {
        System.out.println(name + " is driving.");
    }

    public void soundHorn() {
        System.out.println(name + " honks: Beep beep!");
    }
}