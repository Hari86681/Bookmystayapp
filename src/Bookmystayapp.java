import java.util.HashMap;

public class Bookmystayapp {
    public static void main(String[] args) {
        HashMap<String, Integer> rooms = new HashMap<>();
        rooms.put("Standard", 5);
        rooms.put("Deluxe", 3);
        rooms.put("Suite", 2);
        String roomType = "Deluxe";
        if (rooms.containsKey(roomType) && rooms.get(roomType) > 0) {
            System.out.println("Room available: " + roomType);
            rooms.put(roomType, rooms.get(roomType) - 1);
        } else {
            System.out.println("Room not available");
        }
        System.out.println("Updated Room Inventory:");
        System.out.println(rooms);
    }
}