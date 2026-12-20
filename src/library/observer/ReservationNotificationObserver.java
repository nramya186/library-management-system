package library.observer;

import library.model.Book;
import library.model.Patron;

public interface ReservationNotificationObserver {
    void onBookAvailable(Patron patron, Book book, String branchId);
}