import java.util.Queue;
import java.util.LinkedList;
public class Bookmystayapp{
    public static void main(String[] args) {
        Queue<String> requests = new LinkedList<>();
        requests.add("Hariharan");
        requests.add("Arun");
        requests.add("Karthik");
        System.out.println("Processing Booking Requests:");
        while (!requests.isEmpty()) {
            System.out.println("Booking processed for: " + requests.remove());
        }
    }
}