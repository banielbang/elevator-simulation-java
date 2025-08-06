public class Person {
    private final int id;
    private final int originFloor;
    private final int destinationFloor;

    public Person(int id, int origin, int destination) {
        this.id = id;
        this.originFloor = origin;
        this.destinationFloor = destination;
    }

    public int getOriginFloor() {
        return originFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "Person " + id + " [from " + originFloor + " to " + destinationFloor + "]";
    }
}
