package library.service;

import library.inventory.BranchInventory;
import library.model.Book;
import library.model.Loan;
import library.model.Patron;
import library.observer.BookReturnObserver;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class LendingService {
    private static final Logger LOGGER = Logger.getLogger(LendingService.class.getName());

    private final String branchId;
    private final BranchInventory inventory;
    private final List<Loan> activeLoans = new ArrayList<>();
    private final List<BookReturnObserver> observers = new ArrayList<>();

    public LendingService(String branchId, BranchInventory inventory) {
        this.branchId = branchId;
        this.inventory = inventory;
    }

    public void addObserver(BookReturnObserver o) { observers.add(o); }

    public Loan checkout(Patron patron, Book book) {
        if (!inventory.checkout(book.getIsbn()))
            throw new IllegalStateException("No available copy for " + book.getTitle());
        Loan loan = new Loan(book, patron, LocalDate.now());
        patron.addLoan(loan);
        activeLoans.add(loan);
        LOGGER.info(() -> "Checked out '" + book.getTitle() + "' to " + patron.getName() + " at " + branchId);
        return loan;
    }

    public void returnBook(Patron patron, Book book) {
        Loan loan = activeLoans.stream()
                .filter(l -> l.isActive() && l.getPatron().equals(patron) && l.getBook().equals(book))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No active loan for this patron and book"));
        loan.markReturned(LocalDate.now());
        activeLoans.remove(loan);
        inventory.returnCopy(book.getIsbn());
        LOGGER.info(() -> "Returned '" + book.getTitle() + "' by " + patron.getName() + " at " + branchId);
        observers.forEach(o -> o.onBookReturned(branchId, book));
    }
}