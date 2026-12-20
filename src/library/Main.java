package library;

import library.catalog.SearchType;
import library.core.LibraryBranch;
import library.core.LibrarySystem;
import library.model.Book;
import library.model.Loan;
import library.model.Patron;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();
        system.addBranch(new LibraryBranch("B1", "Main Branch"));
        system.addBranch(new LibraryBranch("B2", "City Branch"));

        Book effectiveJava = new Book("9780134685991", "Effective Java", "Joshua Bloch", 2018, "Programming");
        Book cleanCode = new Book("9780132350884", "Clean Code", "Robert C. Martin", 2008, "Programming");
        Book concurrency = new Book("9780321349606", "Java Concurrency in Practice", "Brian Goetz", 2006, "Programming");

        system.addBook("B1", effectiveJava, 1);
        system.addBook("B1", cleanCode, 1);
        system.addBook("B1", concurrency, 1);

        system.addPatron(new Patron("P1", "Aarav", "aarav@example.com"));
        system.addPatron(new Patron("P2", "Meera", "meera@example.com"));

        Loan loan = system.checkout("B1", "P1", effectiveJava.getIsbn());
        System.out.println("Checked out: " + loan.getBook().getTitle());

        system.reserve("B1", "P2", effectiveJava.getIsbn());
        system.returnBook("B1", "P1", effectiveJava.getIsbn());

        System.out.println("Recommendations for P1:");
        system.recommend("P1", "B1", 2).forEach(b -> System.out.println(" - " + b.getTitle()));

        system.transferBook("B1", "B2", cleanCode.getIsbn(), 1);

        List<Book> results = system.search("B2", SearchType.AUTHOR, "Robert");
        System.out.println("Search results at B2:");
        results.forEach(b -> System.out.println(" - " + b));
    }
}