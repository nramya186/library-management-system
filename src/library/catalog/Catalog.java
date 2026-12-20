package library.catalog;

import library.model.Book;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Catalog {
    private final Map<String, Book> booksByIsbn = new HashMap<>();

    public void add(Book book) { booksByIsbn.put(book.getIsbn(), book); }

    public void update(Book book) {
        if (!booksByIsbn.containsKey(book.getIsbn()))
            throw new IllegalArgumentException("Book not found: " + book.getIsbn());
        booksByIsbn.put(book.getIsbn(), book);
    }

    public void remove(String isbn) { booksByIsbn.remove(isbn); }
    public Optional<Book> findByIsbn(String isbn) { return Optional.ofNullable(booksByIsbn.get(isbn)); }
    public Collection<Book> allBooks() { return List.copyOf(booksByIsbn.values()); }

    public List<Book> search(SearchStrategy strategy, String query) {
        return strategy.search(booksByIsbn.values(), query);
    }
}