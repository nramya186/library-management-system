package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Patron {
    private final String id;
    private String name;
    private String email;
    private final List<Loan> borrowingHistory = new ArrayList<>();

    public Patron(String id, String name, String email) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void updateContactInfo(String name, String email) {
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email);
    }

    public void addLoan(Loan loan) { borrowingHistory.add(loan); }
    public List<Loan> getBorrowingHistory() { return Collections.unmodifiableList(borrowingHistory); }

    @Override public boolean equals(Object o) {
        return o instanceof Patron p && id.equals(p.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return name + " (" + id + ")"; }
}