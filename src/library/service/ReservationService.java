package library.service;

import library.model.Book;
import library.model.Patron;
import library.model.Reservation;
import library.observer.BookReturnObserver;
import library.observer.ReservationNotificationObserver;
import java.util.*;
import java.util.logging.Logger;

public class ReservationService implements BookReturnObserver {
    private static final Logger LOGGER = Logger.getLogger(ReservationService.class.getName());

    private final Map<String, Deque<Reservation>> reservationsByIsbn = new HashMap<>();
    private final List<ReservationNotificationObserver> observers = new ArrayList<>();

    public void addObserver(ReservationNotificationObserver o) { observers.add(o); }

    public void reserve(Patron patron, Book book, String branchId) {
        reservationsByIsbn.computeIfAbsent(book.getIsbn(), k -> new ArrayDeque<>())
                .addLast(new Reservation(patron, book, branchId));
        LOGGER.info(() -> "Reservation for '" + book.getTitle() + "' by " + patron.getName() + " at " + branchId);
    }

    @Override
    public void onBookReturned(String branchId, Book book) {
        Deque<Reservation> queue = reservationsByIsbn.get(book.getIsbn());
        if (queue == null) return;
        Iterator<Reservation> it = queue.iterator();
        while (it.hasNext()) {
            Reservation r = it.next();
            if (r.getBranchId().equals(branchId)) {
                it.remove();
                observers.forEach(o -> o.onBookAvailable(r.getPatron(), book, branchId));
                return;
            }
        }
    }
}