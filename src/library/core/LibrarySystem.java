package library.core;

import library.catalog.SearchType;
import library.model.Book;
import library.model.Loan;
import library.model.Patron;
import library.service.RecommendationService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class LibrarySystem {
    private static final Logger LOGGER = Logger.getLogger(LibrarySystem.class.getName());

    private final Map<String, LibraryBranch> branches = new HashMap<>();
    private final Map<String, Patron> patrons = new HashMap<>();
    private final RecommendationService recommendationService = new RecommendationService();

    public void addBranch(LibraryBranch branch) { branches.put(branch.getId(), branch); }

    public LibraryBranch getBranch(String id) {
        LibraryBranch b = branches.get(id);
        if (b == null) throw new IllegalArgumentException("Unknown branch: " + id);
        return b;
    }

    public void addPatron(Patron p) {
        if (patrons.putIfAbsent(p.getId(), p) != null)
            throw new IllegalArgumentException("Patron already exists: " + p.getId());
    }

    public Patron getPatron(String id) {
        Patron p = patrons.get(id);
        if (p == null) throw new IllegalArgumentException("Unknown patron: " + id);
        return p;
    }

    public void updatePatron(String id, String name, String email) { getPatron(id).updateContactInfo(name, email); }

    public void addBook(String branchId, Book book, int copies) {
        getBranch(branchId).addBook(book, copies);
        LOGGER.info(() -> "Added " + copies + " copies of '" + book.getTitle() + "' to " + branchId);
    }

    public void updateBook(String branchId, Book book) { getBranch(branchId).updateBook(book); }
    public void removeBook(String branchId, String isbn) { getBranch(branchId).removeBook(isbn); }

    public List<Book> search(String branchId, SearchType type, String query) {
        return getBranch(branchId).search(type, query);
    }

    public Loan checkout(String branchId, String patronId, String isbn) {
        return getBranch(branchId).checkout(getPatron(patronId), isbn);
    }

    public void returnBook(String branchId, String patronId, String isbn) {
        getBranch(branchId).returnBook(getPatron(patronId), isbn);
    }

    public void reserve(String branchId, String patronId, String isbn) {
        getBranch(branchId).reserve(getPatron(patronId), isbn);
    }

    public void transferBook(String fromId, String toId, String isbn, int copies) {
        LibraryBranch from = getBranch(fromId);
        LibraryBranch to = getBranch(toId);
        Book book = from.getBook(isbn);
        from.transferOut(isbn, copies);
        to.addBook(book, copies);
        LOGGER.info(() -> "Transferred " + copies + " copies of '" + book.getTitle() + "' from " + fromId + " to " + toId);
    }

    public List<Book> recommend(String patronId, String branchId, int limit) {
        return recommendationService.recommend(getPatron(patronId), getBranch(branchId).allBooks(), limit);
    }
}