# Library Management System

A console-based Library Management System written in Java. It shows Object-Oriented Programming, SOLID principles and design patterns in a small, readable codebase.

## Features

**Core**
- Add, update and remove books, with search by title, author or ISBN
- Add patrons, update their details and track borrowing history
- Check out and return books
- Track available and borrowed copies

**Extensions**
- Multiple library branches, with book transfers between them
- Reservations with notifications when a book becomes available
- Recommendations based on borrowing history (author and genre scoring)

## Design Patterns

| Pattern | Where it is used |
|---|---|
| Strategy | `SearchStrategy` implementations for title, author and ISBN search |
| Factory | `SearchStrategyFactory` creates the right search strategy |
| Observer | Return events trigger reservation notifications |

## SOLID Principles

- **Single Responsibility:** `Catalog` stores books, `BranchInventory` counts copies, `LendingService` handles loans.
- **Open/Closed:** add a new search type by adding a new strategy, without changing existing code.
- **Dependency Inversion:** services depend on small observer interfaces, not concrete classes.

## Project Structure

```text
src/library/
├── Main.java
├── model/       Book, Patron, Loan, Reservation
├── catalog/     Catalog, SearchType, SearchStrategy, SearchStrategyFactory
├── inventory/   BranchInventory
├── observer/    BookReturnObserver, ReservationNotificationObserver, LoggingNotificationObserver
├── service/     LendingService, ReservationService, RecommendationService
└── core/        LibraryBranch, LibrarySystem
```

## Getting Started

**Requirements:** JDK 17 or later

```bash
git clone https://github.com/YOUR-USERNAME/library-management-system.git
cd library-management-system
javac -d out $(find src -name "*.java")
java -cp out library.Main
```

## Example Flow

1. Create two branches and add books.
2. Check out a book to a patron.
3. Another patron reserves it.
4. The first patron returns it, and a notification is logged for the second.
5. Get recommendations, transfer a book to another branch and search it there.

## Technologies

- Java 17+
- Java Collections (`List`, `Map`, `Set`, `Deque`)
- `java.util.logging` for logging

## Possible Improvements

- Unit tests with JUnit
- Due dates and late fees
- Persistence with a database
- REST API with Spring Boot

## Author

Your Name – [GitHub profile](https://github.com/nramya186)
