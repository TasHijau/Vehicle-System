package vehicles;

public abstract class Vehicle {
    protected String name;
    protected int maxPassengers;
    protected double maxSpeed;

    public Vehicle(String name, int maxPassengers, double maxSpeed) {
        this.name = name;
        this.maxPassengers = maxPassengers;
        this.maxSpeed = maxSpeed;
    }

    public abstract void move();

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Max Passengers: " + maxPassengers);
        System.out.println("Max Speed: " + maxSpeed);
    }
}