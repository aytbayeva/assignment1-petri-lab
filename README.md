# Petri Dish Simulation

A small Java assignment that models microbes living and reproducing in a petri dish. The simulation demonstrates classes, constructors, encapsulation, arrays, object interaction, and basic validation.

## Features

- Create microbes with a name, species, energy, and size.
- Feed microbes, apply metabolism, and track whether they are alive.
- Divide microbes when they have enough energy; daughters start in the next generation.
- Manage a fixed-capacity dish, advance simulation ticks, remove dead microbes, and view population statistics.
- Run a standalone test suite covering the main behaviors and boundary cases.

## Project structure

- `src/Microbe.java` — microbe state and behavior.
- `src/PetriDish.java` — dish storage, simulation ticks, and reports.
- `src/Main.java` — sample simulation.
- `src/PetriTests.java` — self-contained tests.
- `docs/classes.png` — class diagram.

## Requirements

Java Development Kit (JDK) 11 or newer.

## Compile and run

From the project root:

```bash
javac src/*.java
java -cp src Main
```

Run the tests:

```bash
java -cp src PetriTests
```

The test program prints a pass/fail summary and exits with a non-zero status if a check fails.
