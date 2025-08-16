# Search Algorithms — Strategy Pattern (Java)

A Java project demonstrating the **Strategy Pattern** by implementing multiple search algorithms under a unified interface.  
The client can switch between strategies (linear search, binary search, etc.) at runtime without altering core logic.

## Overview
- **Context**: `SearchContext` exposes a `search()` method, delegating to the chosen strategy.
- **Strategies**:
  - `LinearSearch` — sequential scan through the array.
  - `BinarySearch` — efficient O(log n) search (requires sorted input).
  - (extensible with more algorithms, e.g. jump search, interpolation search).
- **Client**: selects a strategy and runs searches without depending on concrete implementations.

This showcases **encapsulation of algorithms** and **open/closed principle** from SOLID.

## Tech Stack
- Java 17
- Gradle (wrapper included)
- JUnit 5 (tests)

## Architecture and Key Decisions
- **Strategy Pattern**: interface `SearchStrategy` defines `int search(int[] arr, int target)`.
- **Context**: `SearchContext` accepts any `SearchStrategy` and delegates.
- **Flexibility**: adding a new algorithm only requires implementing the interface.
- **Testing**: unit tests confirm correctness across strategies.

## Features
- Perform searches using different strategies.
- Switch search algorithm at runtime.
- Demonstrate O(n) vs O(log n) behavior in logs/test output.
- Unit tests covering typical cases and edge cases.

## Getting Started

### Prerequisites
- Java 17
- Gradle wrapper (`./gradlew`)

### Build
```bash
./gradlew build