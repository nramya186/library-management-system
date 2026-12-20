package library.model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final Book book;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private LocalDate returnDate;

    public Loan(Book book, Patron patron, LocalDate checkoutDate) {
        this.book = Objects.requireNonNull(book);
        this.patron = Objects.requireNonNull(patron);
        this.checkoutDate = Objects.requireNonNull(checkoutDate);
    }

    public Book getBook() { return book; }
    public Patron getPatron() { return patron; }
    public LocalDate getCheckoutDate() { return checkoutDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isActive() { return returnDate == null; }

    public void markReturned(LocalDate date) {
        if (!isActive()) throw new IllegalStateException("Book already returned");
        this.returnDate = Objects.requireNonNull(date);
    }
}