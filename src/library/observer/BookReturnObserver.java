package library.observer;

import library.model.Book;

public interface BookReturnObserver {
    void onBookReturned(String branchId, Book book);
}