# ShowRoomManagement

A console-based Java application for managing a vehicle showroom's **cars**, **showrooms**, and **employees**, built while practicing Core Java and OOP.

## Features

- Add and view **Cars** (tracks total cars created via a static counter)
- Add and view **Showrooms** (name, address, manager)
- Add and view **Employees** with typed `Department` roles (`SALES`, `SERVICE`, `MANAGER`)
- Input validation with `try/catch` for menu choices and department enum values
- Dynamic storage using `ArrayList`

## Project Structure

```text
ShowRoomManagementSystem/
└── src/
    ├── Main.java               # CLI menu loop & user interaction
    ├── interfaces/
    │   └── Sellable.java       # Interface for sellable items
    └── model/
        ├── Vehicle.java        # Base vehicle class
        ├── Car.java            # Extends Vehicle
        ├── Bike.java           # Extends Vehicle
        ├── Showroom.java       # Showroom entity
        ├── Employee.java       # Employee entity
        └── Department.java     # Employee department enum
```

## How to Compile & Run

From the project root:

```bash
javac -d out src/Main.java src/interfaces/*.java src/model/*.java
java -cp out Main
```

## Java Concepts Practiced

- Packages & imports (`model`, `interfaces`)
- Encapsulation, inheritance, interfaces, and `@Override toString()`
- `enum` and `static` members
- Collections (`ArrayList`) and generics
- Exception handling (`NumberFormatException`, `IllegalArgumentException`)
- User input with `Scanner`
