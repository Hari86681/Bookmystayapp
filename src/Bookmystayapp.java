import java.util.HashMap;

public class Bookmystayapp {
    public static void main(String[] args) {
        HashMap<String, Integer> rooms = new HashMap<>();
        rooms.put("Standard", 5);
        rooms.put("Deluxe", 3);
        rooms.put("Suite", 2);
        System.out.println("Available Rooms:");
        for (String room : rooms.keySet()) {
            System.out.println(room + " : " + rooms.get(room) + " rooms available");
        }
    }
}