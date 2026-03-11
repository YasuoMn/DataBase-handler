
# Database Handler — Java backend example

A small Java backend prototype for managing servers, resource groups, and users. The program reads input files (with a fixed header format) and executes SQL-like commands to manipulate an in-memory database.

## Overview

- The application processes an input file line-by-line (ignoring the header) and creates `Command` objects that are executed in sequence.
- A `Factory` is used to construct command and user objects according to the input type.
- The in-memory `Database` is implemented as a `Singleton` to ensure a single shared instance.

## Key Components

- **Main logic**: The main loop reads the input file (given as the argument when executing, you can add as many arguments as you want) and uses the `Command` pattern to build and execute operations. Different command types are produced by `CommandFactory`.
- **Database**: Holds datasets and utility methods. Implemented as a singleton.
- **ResourceGroup**: Contains utility methods and implements `AlertObserver` to notify users when alerts are raised.
- **Alert**: Alert implementation used to notify observers.
- **Server**: Instances are created using the Builder pattern to allow optional fields and clearer construction.
- **Exceptions**: Custom exceptions include a descriptive prefix to indicate the error type.

## Design Patterns Used

- Factory: for creating users and commands.
- Singleton: for the `Database` instance.
- Builder: for `Server` construction.
- Command: to encapsulate operations processed by `Main`.
- Observer: `ResourceGroup` notifies users about alerts.

## Project Structure

- Source code: [java/org/example](java/org/example)
- Example input files and references: [resources](resources)

The `java/org/example` folder contains the main classes used by the program (e.g. `Main`, `Command`, `Database`, `ResourceGroup`, `Server`, various `Command` implementations, factories and exceptions).

## Running the Project

This is a plain Java project. Example commands to compile and run from the repository root:

```bash
javac -d out java/org/example/*.java
java -cp out org.example.Main resources/01-servers-normal-load/servers_01.in
```

Adjust the input file path to any of the example files in the `resources` folder.

## Notes

- Example input files with headers are provided under the `resources/` directory (e.g., `01-servers-normal-load/servers_01.in`).
