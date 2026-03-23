import java.io.*;
import java.util.*;

public class Main {

    static class Reservation implements Serializable {
        private String id;
        private String guest;
        private String roomType;

        public Reservation(String id, String guest, String roomType) {
            this.id = id;
            this.guest = guest;
            this.roomType = roomType;
        }

        @Override
        public String toString() {
            return id + " - " + guest + " - " + roomType;
        }
    }

    static class SystemState implements Serializable {
        Map<String, Integer> inventory;
        List<Reservation> bookings;

        public SystemState(Map<String, Integer> inventory, List<Reservation> bookings) {
            this.inventory = inventory;
            this.bookings = bookings;
        }
    }

    static class BookingSystem {
        Map<String, Integer> inventory = new HashMap<>();
        List<Reservation> bookings = new ArrayList<>();

        public BookingSystem() {
            inventory.put("Single", 2);
            inventory.put("Double", 2);
        }

        public void addBooking(String id, String guest, String roomType) {
            int count = inventory.getOrDefault(roomType, 0);
            if (count > 0) {
                inventory.put(roomType, count - 1);
                bookings.add(new Reservation(id, guest, roomType));
                System.out.println("Booked: " + id);
            } else {
                System.out.println("No rooms available");
            }
        }

        public void showData() {
            System.out.println("Inventory: " + inventory);
            System.out.println("Bookings:");
            for (Reservation r : bookings) {
                System.out.println(r);
            }
        }
    }

    static class PersistenceService {

        private static final String FILE_NAME = "data.ser";

        public static void save(SystemState state) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                oos.writeObject(state);
                System.out.println("State Saved");
            } catch (Exception e) {
                System.out.println("Save Failed");
            }
        }

        public static SystemState load() {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                return (SystemState) ois.readObject();
            } catch (Exception e) {
                System.out.println("No previous data found, starting fresh");
                return null;
            }
        }
    }

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        SystemState loadedState = PersistenceService.load();

        if (loadedState != null) {
            system.inventory = loadedState.inventory;
            system.bookings = loadedState.bookings;
            System.out.println("State Restored");
        }

        system.addBooking("R101", "John", "Single");
        system.addBooking("R102", "Alice", "Double");

        system.showData();

        SystemState state = new SystemState(system.inventory, system.bookings);
        PersistenceService.save(state);
    }
}