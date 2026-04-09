package vehicles;

public class PoliceCar extends Vehicle implements Drivable, IsEmergency {

    private boolean sirenOn;

    public PoliceCar(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed);
        this.sirenOn = false;
    }

    @Override
    public void move() {
        System.out.println(name + " is patrolling the streets.");
    }

    @Override
    public void drive() {
        System.out.println(name + " is driving fast.");
    }

    @Override
    public void soundSiren() {
        sirenOn = true;
        System.out.println(name + " siren: WEE WOO WEE WOO");
    }

    public void chaseSuspect() {
        System.out.println(name + " is chasing a suspect!");
    }

    public boolean isSirenOn() {
        return sirenOn;
    }
}