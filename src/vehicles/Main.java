package vehicles;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Vehicle> myList = new ArrayList<>();

        myList.add(new Jeep("Jeep Wrangler", 5, 180));
        myList.add(new Frigate("War Frigate", 200, 70));
        myList.add(new Hovercraft("HoverX", 10, 120));
        myList.add(new PoliceCar("Police Cruiser", 4, 220));

        System.out.println("=== MOVE ALL VEHICLES ===");
        for (Vehicle v : myList) {
            v.move();
        }

        System.out.println("\n=== SPECIAL CAPABILITIES ===");
        for (Vehicle v : myList) {

            if (v instanceof Drivable) {
                ((Drivable) v).drive();
            }

            if (v instanceof Sailable) {
                ((Sailable) v).sail();
            }

            if (v instanceof IsEmergency) {
                ((IsEmergency) v).soundSiren();
            }
        }
    }
}