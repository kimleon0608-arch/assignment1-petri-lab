Assignment 1: Petri Lab

1. What the program does
The program simulates microbes living in a Petri dish. Every microbe has energy, which it gains by eating and spends on metabolism each tick (bigger microbes spend more). A microbe with at least 80 energy divides into a parent and a daughter that each get half. A microbe whose energy reaches 0 dies and can be removed from the dish. `Main` runs 8 ticks and prints a report after each one.

2. How to compile and run
Requires Java 17 or newer.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

3. Screenshots
Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

4. Questions
A microbe can't change its species, so `species` is `final`. Energy should change only by the rules: eating, living and dividing. With a setter, any code could give a microbe 500 energy or bring its energy back after it died. Generation is a fact about where the microbe came from, so only `divide()` sets it.

`add()` increases `count` while the loop is running. If the loop went up to `count`, it would also visit the daughters born during this tick. Today nothing would happen, because a daughter has at most 50 energy, but then the code would be correct only by coincidence. If the division threshold or the split rule changed, daughters could divide in the tick they were born. `before` makes the rule explicit: only microbes that existed when the tick started take part in it.

5. AI use
Claude AI used for assistance