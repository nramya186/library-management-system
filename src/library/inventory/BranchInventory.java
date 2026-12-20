package library.inventory;

import java.util.HashMap;
import java.util.Map;

public class BranchInventory {
    private final Map<String, Integer> available = new HashMap<>();
    private final Map<String, Integer> borrowed = new HashMap<>();

    public synchronized void addCopies(String isbn, int copies) {
        if (copies <= 0) throw new IllegalArgumentException("Copies must be positive");
        available.merge(isbn, copies, Integer::sum);
    }

    public synchronized boolean checkout(String isbn) {
        int count = available.getOrDefault(isbn, 0);
        if (count == 0) return false;
        available.put(isbn, count - 1);
        borrowed.merge(isbn, 1, Integer::sum);
        return true;
    }

    public synchronized void returnCopy(String isbn) {
        int b = borrowed.getOrDefault(isbn, 0);
        if (b == 0) throw new IllegalStateException("No borrowed copy for ISBN " + isbn);
        borrowed.put(isbn, b - 1);
        available.merge(isbn, 1, Integer::sum);
    }

    public synchronized int availableCopies(String isbn) { return available.getOrDefault(isbn, 0); }
    public synchronized int borrowedCopies(String isbn) { return borrowed.getOrDefault(isbn, 0); }
    public synchronized int totalCopies(String isbn) { return availableCopies(isbn) + borrowedCopies(isbn); }

    public synchronized void transferOut(String isbn, int copies) {
        int count = available.getOrDefault(isbn, 0);
        if (copies <= 0 || count < copies)
            throw new IllegalStateException("Not enough available copies to transfer");
        available.put(isbn, count - copies);
    }
}