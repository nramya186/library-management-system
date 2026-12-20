package library.catalog;

import library.model.Book;
import java.util.Collection;
import java.util.List;

public interface SearchStrategy {
    List<Book> search(Collection<Book> books, String query);
}