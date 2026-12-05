# Java Fundamentals

My study repository for core Java: from syntax and control flow to object-oriented design, generics and multithreading. It started with the [Bro Code](https://www.youtube.com/@BroCodez) Java course and grew into my own exercises and small OOP projects.

## Highlights: OOP projects

Small domain models I designed myself, each using abstract classes, interfaces, inheritance, composition and encapsulation.

| Project | What it models | Concepts |
|---|---|---|
| [`hotel`](src/projects/hotel) | Rooms, guests and bookings with check-in/check-out | Abstract `Room`, `StandardRoom` / `SuiteRoom`, `Premium` interface |
| [`library`](src/projects/library) | Loans of books and DVDs to members | Abstract `LibraryItem`, `AgeRestricted` interface, money handling |
| [`parking`](src/projects/parking) | Parking lot with tickets per vehicle type | Abstract `Vehicle`, `Car` / `Motorcycle` / `ElectricCar`, `Electric` interface |
| [`store`](src/projects/store) | Customers, products and orders | Abstract `Product`, `Drink` / `Sandwich`, `Chillable` interface |
| [`soundequipment`](src/projects/soundequipment) | Rental of sound equipment for a client | Abstract `Equipment`, `Microphone` / `Speaker` / `Reflector`, `Tester` interface, interactive menu |
| [`studenttraining`](src/projects/studenttraining) | Gym workouts and calories burned per student | Composition, collections |
| [`playlist`](src/projects/playlist) | Interactive playlist manager | `ArrayList`, menus, input handling |

## Repository structure

```
src/
├── fundamentals/   variables, input, arithmetic, operators, printf, strings,
│                   conditions & loops, switches, arrays & ArrayList, methods,
│                   enums, exceptions
├── oop/            classes & objects, constructors, static/super, getters & setters,
│                   toString, inheritance, method overriding, polymorphism,
│                   abstraction, interfaces, aggregation, composition,
│                   anonymous classes, wrapper classes
├── advanced/       collections (HashMap), generics, file I/O, date & time,
│                   threads & multithreading, timer tasks, Swing GUI
├── projects/       my OOP projects (table above)
├── practice/       my own console apps: hangman, music player, countdown,
│                   banking, calculators, quiz, slot machine, rock-paper-scissors...
└── course/         the same kind of exercises as solved in the Bro Code course
```

Each folder is a Java package that matches its path (e.g. `src/oop/inheritance` → `package oop.inheritance;`).

## How to run

Requires JDK 17+ (built and tested with JDK 21). Run commands from the repository root, so the programs that read files (`.txt`, `.wav`) find them.

```bash
# compile everything
javac -d out $(find src -name "*.java")

# run any class with a main method, using its package name
java -cp out projects.hotel.Main
java -cp out practice.hangman.Main
java -cp out practice.NumberGuessingGame
java -cp out oop.polymorphism.Main
```

On Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out projects.hotel.Main
```

Or open the folder in VS Code / IntelliJ with `src` as the source root and run any `Main` directly.
