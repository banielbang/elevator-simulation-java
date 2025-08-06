# Elevator Simulation (Java)

This project simulates a multi-floor elevator system using Java. It models people waiting on different floors, elevator movement, and pickup/drop-off logic using object-oriented design.

## Features
- Randomly generated people with origin and destination floors
- Elevator moves sequentially to pick up and drop off passengers
- Simulates elevator movement with time delay
- Modular design (Elevator, Person, Floor, Simulation)

## File Structure

| File | Description |
|------|-------------|
| `Main.java` | Program entry point |
| `Elevator.java` | Handles movement and state of the elevator |
| `Person.java` | Stores passenger info (ID, origin, destination) |
| `Floor.java` | Manages a queue of people waiting |
| `Simulation.java` | Runs the simulation |

## How to Compile and Run

```bash
# Compile
javac -d out src/*.java

# Run
java -cp out Main
