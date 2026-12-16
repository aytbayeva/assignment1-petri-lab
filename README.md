# Petri Lab: Grow Your First Colony

This Java program simulates microbes living in a fixed-capacity petri dish. Microbes consume energy through metabolism, can eat, divide into a next-generation daughter, and die when their energy reaches zero. The dish advances the simulation in ticks and reports its population, strongest living microbe, and average energy.

## Requirements

Java 17 or newer.

## Compile and run

From the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

The test program prints each check and a final passed/failed count. The build output goes into `out/`, which is ignored by Git.

## Screenshots

### Main simulation

![Main simulation output](docs/screenshots/main-1.png)
![Main simulation output, continued](docs/screenshots/main-2.png)
![Final simulation report](docs/screenshots/main-end.png)

### All tests passing

![PetriTests output showing all checks passing](docs/screenshots/tests.png)

## Project structure

- `src/Microbe.java` — microbe state and behavior.
- `src/PetriDish.java` — dish storage, simulation ticks, and reports.
- `src/Main.java` — sample simulation with five microbes from two species.
- `src/PetriTests.java` — self-contained tests.
- `docs/classes.png` — class diagram.
- `docs/screenshots/` — screenshots of the sample run and test results.
## AI Use

I used ChatGPT to help write and improve this README. It also helped me compare my project with the assignment requirements. I reviewed the suggestions and made the final changes myself. AI was not used to write the Java classes.
