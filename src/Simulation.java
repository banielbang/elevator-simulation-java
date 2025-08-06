import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulation {
    private List<Floor> floors;
    private Elevator elevator;
    private int totalFloors;
    private int personCounter;

    public Simulation(int totalFloors) {
        this.totalFloors = totalFloors;
        this.elevator = new Elevator();
        this.floors = new ArrayList<>();
        this.personCounter = 1;

        for (int i = 0; i < totalFloors; i++) {
            floors.add(new Floor(i));
        }

        generateRandomPeople(10);
    }

    private void generateRandomPeople(int numPeople) {
        Random rand = new Random();
        for (int i = 0; i < numPeople; i++) {
            int origin = rand.nextInt(totalFloors);
            int dest;
            do {
                dest = rand.nextInt(totalFloors);
            } while (dest == origin);

            Person p = new Person(personCounter++, origin, dest);
            floors.get(origin).addPerson(p);
        }
    }

    public void run() {
        for (int i = 0; i < totalFloors; i++) {
            Floor floor = floors.get(i);
            if (floor.hasWaitingPeople()) {
                System.out.println("\nPeople waiting at floor " + i + ":");
                for (Person p : floor.getWaitingQueue()) {
                    System.out.println(" - " + p);
                }

                while (floor.hasWaitingPeople()) {
                    Person p = floor.getNextPerson();
                    elevator.moveToFloor(p.getOriginFloor());
                    elevator.openDoors();
                    System.out.println("Picked up " + p);
                    elevator.moveToFloor(p.getDestinationFloor());
                    System.out.println("Dropped off " + p + "\n");
                }
            }
        }

        System.out.println("Simulation complete.");
    }
}
