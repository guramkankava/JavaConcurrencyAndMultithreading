# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

This is a Gradle Java project (JUnit 5 for tests).

```bash
./gradlew build          # compile + run tests
./gradlew test           # run all tests
./gradlew test --tests "com.github.guramkankava.MyTestClass.myMethod"  # run a single test
```

Each concurrency example has its own `main` method. Run directly via:
```bash
java -cp build/classes/java/main <package>.<ClassName>
# e.g. java -cp build/classes/java/main volatiles.Starter
```

## Project Overview

A learning/exploration project demonstrating Java concurrency and multithreading concepts. Code lives under `src/main/java/` organized by topic:

- **`volatiles`** — Demonstrates `volatile` keyword semantics (visibility guarantees, happens-before, interaction with `synchronized`).
- **`synchronization`** — Demonstrates `synchronized` blocks/methods, including synchronized lambdas and thread-safe vs unsafe exchange patterns.

Each package is a standalone example with its own entry point—there is no shared application framework connecting them.

Examples are based on [Jakob Jenkov's Java Concurrency tutorials](https://jenkov.com/tutorials/java-concurrency/index.html).