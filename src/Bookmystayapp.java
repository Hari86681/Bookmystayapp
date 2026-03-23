import java.util.*;

public class Main {

    static class InvalidBookingException extends Exception {
        public InvalidBookingException(String message) {
            super(message);
        }
    }

    static class Reservation {
        private String reservationId;
        private String guestName;
        private String roomType;

        public Reservation(String reservationId, String guestName, String roomType) {
            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
        }

        @Override
        public String toString() {
            return "Reservation ID: " + reservationId + ", Guest: " + guestName + ", Room: " + roomType;
        }
    }

    static class BookingSystem {
        private Map<String, Integer> inventory = new HashMap<>();

        public BookingSystem() {
            inventory.put("Single", 2);
            inventory.put("Double", 2);
        }

        public Reservation createBooking(String id, String name, String roomType) throws InvalidBookingException {

            if (!inventory.containsKey(roomType)) {
                throw new InvalidBookingException("Invalid room type: " + roomType);
            }

            int available = inventory.get(roomType);

            if (available <= 0) {
                throw new InvalidBookingException("No rooms available for type: " + roomType);
            }

            inventory.put(roomType, available - 1);

            return new Reservation(id, name, roomType);
        }
    }

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        try {
            Reservation r1 = system.createBooking("R101", "John", "Single");
            System.out.println(r1);

            Reservation r2 = system.createBooking("R102", "Alice", "Triple");
            System.out.println(r2);

        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }

        try {
            Reservation r3 = system.createBooking("R103", "David", "Single");
            System.out.println(r3);

            Reservation r4 = system.createBooking("R104", "Sam", "Single");
            System.out.println(r4);

        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }
    }
}