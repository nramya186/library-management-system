package library.catalog;

import java.util.Locale;

public final class SearchStrategyFactory {
    private SearchStrategyFactory() {}

    public static SearchStrategy create(SearchType type) {
        switch (type) {
            case TITLE:
                return (books, q) -> books.stream()
                        .filter(b -> b.getTitle().toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))
                        .toList();
            case AUTHOR:
                return (books, q) -> books.stream()
                        .filter(b -> b.getAuthor().toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))
                        .toList();
            case ISBN:
                return (books, q) -> books.stream()
                        .filter(b -> b.getIsbn().equals(q))
                        .toList();
            default:
                throw new IllegalArgumentException("Unsupported search type: " + type);
        }
    }
}