package vehicles;

public class Frigate extends Vehicle implements Sailable {

    public Frigate(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed);
    }

    @Override
    public void move() {
        System.out.println(name + " is moving on sea.");
    }

    @Override
    public void sail() {
        System.out.println(name + " is sailing.");
    }

    public void fireGun() {
        System.out.println(name + " fires its guns!");
    }
}