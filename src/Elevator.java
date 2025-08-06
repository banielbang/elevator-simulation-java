public class Elevator {
    private int currentFloor;
    private boolean doorsOpen;
    private Direction currentDirection;

    public Elevator() {
        this.currentFloor = 0; // lobby
        this.doorsOpen = false;
        this.currentDirection = Direction.UP;
    }

    public void moveToFloor(int targetFloor) {
        System.out.println("Closing doors.");
        doorsOpen = false;

        System.out.println("Moving from floor " + currentFloor + " to floor " + targetFloor + ".");
        try {
            Thread.sleep(1000 * Math.abs(targetFloor - currentFloor)); // simulate the time it takes to move
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        currentFloor = targetFloor;
        System.out.println("Arrived at " + currentFloor);
        openDoors();
    }
    
    public void openDoors() {
        doorsOpen = true;
        System.out.println("Doors are now open.");
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }

    public void setCurrentDirection(Direction dir) {
        this.currentDirection = dir;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }
}