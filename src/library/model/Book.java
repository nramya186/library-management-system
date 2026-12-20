package library.model;

import java.util.Objects;

public final class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int publicationYear;
    private final String genre;

    public Book(String isbn, String title, String author, int publicationYear, String genre) {
        this.isbn = requireText(isbn, "ISBN");
        this.title = requireText(title, "Title");
        this.author = requireText(author, "Author");
        this.publicationYear = publicationYear;
        this.genre = genre == null ? "General" : genre;
    }

    private static String requireText(String v, String field) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException(field + " cannot be blank");
        return v;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public String getGenre() { return genre; }

    @Override public boolean equals(Object o) {
        return o instanceof Book b && isbn.equals(b.isbn);
    }
    @Override public int hashCode() { return Objects.hash(isbn); }
    @Override public String toString() {
        return title + " by " + author + " (" + publicationYear + ", ISBN: " + isbn + ")";
    }
}
