package library.core;

import library.catalog.Catalog;
import library.catalog.SearchStrategyFactory;
import library.catalog.SearchType;
import library.inventory.BranchInventory;
import library.model.Book;
import library.model.Loan;
import library.model.Patron;
import library.observer.LoggingNotificationObserver;
import library.service.LendingService;
import library.service.ReservationService;
import java.util.List;

public class LibraryBranch {
    private final String id;
    private final String name;
    private final Catalog catalog = new Catalog();
    private final BranchInventory inventory = new BranchInventory();
    private final LendingService lendingService;
    private final ReservationService reservationService = new ReservationService();

    public LibraryBranch(String id, String name) {
        this.id = id;
        this.name = name;
        this.lendingService = new LendingService(id, inventory);
        this.lendingService.addObserver(reservationService);
        this.reservationService.addObserver(new LoggingNotificationObserver());
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public void addBook(Book book, int copies) {
        catalog.add(book);
        inventory.addCopies(book.getIsbn(), copies);
    }

    public void updateBook(Book book) { catalog.update(book); }

    public void removeBook(String isbn) {
        if (inventory.totalCopies(isbn) > 0)
            throw new IllegalStateException("Cannot remove book while copies still exist");
        catalog.remove(isbn);
    }

    public Book getBook(String isbn) {
        return catalog.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));
    }

    public List<Book> search(SearchType type, String query) {
        return catalog.search(SearchStrategyFactory.create(type), query);
    }

    public Loan checkout(Patron patron, String isbn) { return lendingService.checkout(patron, getBook(isbn)); }
    public void returnBook(Patron patron, String isbn) { lendingService.returnBook(patron, getBook(isbn)); }

    public void reserve(Patron patron, String isbn) {
        Book book = getBook(isbn);
        if (inventory.availableCopies(isbn) > 0)
            throw new IllegalStateException("Book is available; borrow it instead of reserving");
        reservationService.reserve(patron, book, id);
    }

    public int availableCopies(String isbn) { return inventory.availableCopies(isbn); }
    public int borrowedCopies(String isbn) { return inventory.borrowedCopies(isbn); }
    public void transferOut(String isbn, int copies) { inventory.transferOut(isbn, copies); }
    public List<Book> allBooks() { return List.copyOf(catalog.allBooks()); }
}