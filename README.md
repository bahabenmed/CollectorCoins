# CollectorCoins

A small space-themed desktop game written in Java using Swing and AWT, developed as a first-semester university project for Object-Oriented Software Development.

## Gameplay

Move the shuttle with the left and right arrow keys. Collect falling coins to earn five points each and avoid aliens. A collision with an alien ends the game. Relaunch the application to play again.

## Gameplay Screenshot

![CollectorCoins Gameplay](gameplay.png)

## Technical concepts

- Object-oriented design with a shared `GameObject` interface
- Polymorphism and collections (`ArrayList<GameObject>`)
- Swing rendering, keyboard events and a timer-based game loop
- Rectangle-based collision detection and randomized spawning

## Run locally

Install a JDK (Java 17 or newer recommended). Open a terminal in the repository root:

```sh
javac -d out src/*.java
java -cp out CollectorCoins
```

Run from the repository root so the game can locate its image assets. A graphical desktop environment is required.

## Project structure

- `CollectorCoins.java`: application entry point
- `GamePanel.java`: game loop, rendering and input
- `GameObject.java`: shared object interface
- `Shuttle.java`, `Coin.java`, `Alien.java`: game entities

## Possible improvements

- Restart functionality
- Improved resource loading and encapsulation
- Automated tests for game logic
