package library.service;

import library.model.Book;
import library.model.Patron;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RecommendationService {

    public List<Book> recommend(Patron patron, Collection<Book> allBooks, int limit) {
        Set<String> borrowed = patron.getBorrowingHistory().stream()
                .map(l -> l.getBook().getIsbn()).collect(Collectors.toSet());
        Map<String, Long> authors = patron.getBorrowingHistory().stream()
                .map(l -> l.getBook().getAuthor())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<String, Long> genres = patron.getBorrowingHistory().stream()
                .map(l -> l.getBook().getGenre())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return allBooks.stream()
                .filter(b -> !borrowed.contains(b.getIsbn()))
                .sorted(Comparator.comparingLong((Book b) -> score(b, authors, genres)).reversed()
                        .thenComparing(Book::getTitle))
                .limit(limit)
                .toList();
    }

    private long score(Book b, Map<String, Long> authors, Map<String, Long> genres) {
        return authors.getOrDefault(b.getAuthor(), 0L) * 2 + genres.getOrDefault(b.getGenre(), 0L);
    }
}