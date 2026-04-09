package vehicles;

public class Hovercraft extends Vehicle implements Drivable, Sailable {

    public Hovercraft(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed);
    }

    @Override
    public void move() {
        System.out.println(name + " is moving on land and sea.");
    }

    @Override
    public void drive() {
        System.out.println(name + " is driving on land.");
    }

    @Override
    public void sail() {
        System.out.println(name + " is sailing on water.");
    }

    public void enterLand() {
        System.out.println(name + " transitions to land mode.");
    }

    public void enterSea() {
        System.out.println(name + " transitions to sea mode.");
    }
}