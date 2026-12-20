package library.observer;

import library.model.Book;
import library.model.Patron;
import java.util.logging.Logger;

public class LoggingNotificationObserver implements ReservationNotificationObserver {
    private static final Logger LOGGER = Logger.getLogger(LoggingNotificationObserver.class.getName());

    @Override
    public void onBookAvailable(Patron patron, Book book, String branchId) {
        LOGGER.info(() -> "NOTIFICATION to " + patron.getEmail() + ": '" + book.getTitle()
                + "' is now available at branch " + branchId);
    }
}