import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;
class Bookingmystayapp {
    public static void main(String[] args) {
        HashMap<String, Integer> rooms = new HashMap<>();
        rooms.put("Standard", 2);
        rooms.put("Deluxe", 1);
        Queue<String> requests = new LinkedList<>();
        requests.add("Hariharan");
        requests.add("Arun");
        requests.add("Karthik");
        String roomType = "Standard";
        while (!requests.isEmpty()) {
            String guest = requests.remove();
            if (rooms.containsKey(roomType) && rooms.get(roomType) > 0) {
                rooms.put(roomType, rooms.get(roomType) - 1);
                System.out.println("Room booked for: " + guest);
            } else {
                System.out.println("No rooms available for: " + guest);
            }
        }
        System.out.println("Remaining Rooms: " + rooms);
    }
}