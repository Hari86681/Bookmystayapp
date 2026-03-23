import java.util.*;

public class Main {

    static class Reservation {
        private String reservationId;
        private String guestName;
        private String roomType;
        private String roomId;

        public Reservation(String reservationId, String guestName, String roomType, String roomId) {
            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
            this.roomId = roomId;
        }

        public String getReservationId() {
            return reservationId;
        }

        public String getRoomType() {
            return roomType;
        }

        public String getRoomId() {
            return roomId;
        }

        @Override
        public String toString() {
            return "Reservation ID: " + reservationId + ", Guest: " + guestName + ", RoomType: " + roomType + ", RoomID: " + roomId;
        }
    }

    static class BookingSystem {
        private Map<String, Integer> inventory = new HashMap<>();
        private Map<String, Reservation> activeBookings = new HashMap<>();
        private Stack<String> releasedRooms = new Stack<>();

        public BookingSystem() {
            inventory.put("Single", 2);
            inventory.put("Double", 2);
        }

        public Reservation createBooking(String id, String name, String roomType) {
            int count = inventory.getOrDefault(roomType, 0);

            if (count <= 0) {
                System.out.println("No rooms available for type: " + roomType);
                return null;
            }

            String roomId = roomType + (count);
            inventory.put(roomType, count - 1);

            Reservation r = new Reservation(id, name, roomType, roomId);
            activeBookings.put(id, r);

            return r;
        }

        public void cancelBooking(String reservationId) {

            if (!activeBookings.containsKey(reservationId)) {
                System.out.println("Cancellation Failed: Invalid reservation ID");
                return;
            }

            Reservation r = activeBookings.remove(reservationId);

            releasedRooms.push(r.getRoomId());

            inventory.put(r.getRoomType(), inventory.get(r.getRoomType()) + 1);

            System.out.println("Cancelled: " + r);
        }

        public void showReleasedRooms() {
            System.out.println("Released Rooms Stack: " + releasedRooms);
        }
    }

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        Reservation r1 = system.createBooking("R101", "John", "Single");
        Reservation r2 = system.createBooking("R102", "Alice", "Single");

        System.out.println(r1);
        System.out.println(r2);

        system.cancelBooking("R101");
        system.cancelBooking("R200");

        system.showReleasedRooms();
    }
}