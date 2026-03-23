import java.util.*;

public class Main {

    static class Reservation {
        private String reservationId;
        private String guestName;

        public Reservation(String reservationId, String guestName) {
            this.reservationId = reservationId;
            this.guestName = guestName;
        }

        public String getReservationId() {
            return reservationId;
        }

        public String getGuestName() {
            return guestName;
        }

        @Override
        public String toString() {
            return "Reservation ID: " + reservationId + ", Guest: " + guestName;
        }
    }

    static class BookingHistory {
        private List<Reservation> reservations = new ArrayList<>();

        public void addReservation(Reservation reservation) {
            reservations.add(reservation);
        }

        public List<Reservation> getAllReservations() {
            return new ArrayList<>(reservations);
        }
    }

    static class BookingReportService {

        public void printAllBookings(List<Reservation> reservations) {
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }

        public void printSummary(List<Reservation> reservations) {
            System.out.println("Total Bookings: " + reservations.size());
        }
    }

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        Reservation r1 = new Reservation("R101", "John");
        Reservation r2 = new Reservation("R102", "Alice");
        Reservation r3 = new Reservation("R103", "David");

        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        List<Reservation> storedReservations = history.getAllReservations();

        System.out.println("Booking History:");
        reportService.printAllBookings(storedReservations);

        reportService.printSummary(storedReservations);
    }
}