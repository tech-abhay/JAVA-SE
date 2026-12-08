# Java SE Backend Fundamentals

Hands-on Core Java SE practice for backend development: multithreading, concurrency, File I/O, NIO, collections, and more.
Everything here is plain Java, with no Spring or other frameworks, so the fundamentals are strong before moving on to backend frameworks.

## What's Inside

- **Core and OOP**: classes, objects, inheritance, polymorphism, abstraction, interfaces, `static` and `final`
- **Multithreading**: `Thread`, `Runnable`, synchronization, locks, deadlocks
- **Concurrency utilities**: `ExecutorService`, `Callable`, `Future`, `CompletableFuture`, `ConcurrentHashMap`
- **I/O**: file handling, streams, readers/writers, serialization
- **NIO**: `Path`, `Files`, buffers, channels
- **Collections and Streams**: lists, maps, sets, Stream API
- **Exception handling and Java 8+ features**: lambdas, `Optional`, records

## Requirements

- JDK 17 or higher
- Any IDE (IntelliJ IDEA, Eclipse, VS Code)

## How to Run

1. Clone the repo:
   ```bash
   git clone https://github.com/<your-username>/java-se-backend-fundamentals.git
   cd java-se-backend-fundamentals
   ```
2. Open the folder in your IDE.
3. Run any class that has a `main` method.

### From the terminal (no IDE needed)

Each lecture file is self-contained. The file name must match the public class name:

```bash
javac lec11Functions.java
java lec11Functions
```

## Project Structure

```
java-se-backend-fundamentals/
├── lec11Functions.java        # functions, overloading, chaining, recursion
├── lec14Object.java           # objects, call by value, shallow vs deep copy
├── lec15StaticnFinal.java     # static and final keywords
├── lec16Inheritance.java      # inheritance, overriding, polymorphism
└── ...                        # more lectures added as I progress
```

## Progress

| Phase | Topics | Status |
|-------|--------|--------|
| Basics | variables, loops, arrays, functions, objects, static/final | Done |
| OOP | inheritance, abstraction, interfaces, encapsulation | In progress |
| Strings, Arrays, Exceptions | String pool, StringBuilder, custom exceptions | Pending |
| Generics and Collections | Generics, HashMap internals, Comparator | Pending |
| Functional Java | Lambda, Optional, Streams | Pending |
| I/O and Date-Time | File I/O, NIO, serialization | Pending |
| Concurrency | Threads, locks, ExecutorService, CompletableFuture | Pending |
| Internals and Modern Java | JVM and GC, reflection, design patterns | Pending |

## Goal

Build a solid foundation in Java SE before moving on to backend frameworks like Spring Boot.
