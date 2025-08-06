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

    private void serveFloor(Floor floor, Direction dir) {
        List<Person> remaining = new ArrayList<>();

        while (floor.hasWaitingPeople()) {
            Person p = floor.getNextPerson();
            if (p.getDirection() == dir) {
                elevator.moveToFloor(p.getOriginFloor());
                elevator.openDoors();
                System.out.println("Picked up " + p);
                elevator.moveToFloor(p.getDestinationFloor());
                System.out.println("Dropped off " + p + "\n");
            } else {
                // save for later when going the opposite direction
                remaining.add(p);
            }
        }

        // put people back in queue who weren't served this round
        for (Person p : remaining) {
            floor.addPerson(p);
        }
    }


    public void run() {
        System.out.println("Starting directional priority simulation...\n");

        Direction[] directions = {Direction.UP, Direction.DOWN};

        for (Direction dir : directions) {
            elevator.setCurrentDirection(dir);
            System.out.println("Serving all " + dir + " requests:");

            if (dir == Direction.UP) {
                for (int i = 0; i < totalFloors; i++) {
                    serveFloor(floors.get(i), dir);
                }
            } else {
                for (int i = totalFloors - 1; i >= 0; i--) {
                    serveFloor(floors.get(i), dir);
                }
            }
        }

        System.out.println("All directional requests complete.");
    }   

}
