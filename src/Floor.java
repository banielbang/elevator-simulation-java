import java.util.LinkedList;
import java.util.Queue;

public class Floor {
    private final int floorNumber;
    private Queue<Person> waitingPeople;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.waitingPeople = new LinkedList<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void addPerson(Person person) {
        waitingPeople.add(person);
    }

    public Person getNextPerson() {
        return waitingPeople.poll();
    }

    public boolean hasWaitingPeople() {
        return !waitingPeople.isEmpty();
    }

    public Queue<Person> getWaitingQueue() {
        return waitingPeople;
    }
}
