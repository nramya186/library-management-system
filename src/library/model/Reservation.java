package library.model;

public class Reservation {
    private final Patron patron;
    private final Book book;
    private final String branchId;

    public Reservation(Patron patron, Book book, String branchId) {
        this.patron = patron;
        this.book = book;
        this.branchId = branchId;
    }

    public Patron getPatron() { return patron; }
    public Book getBook() { return book; }
    public String getBranchId() { return branchId; }
}