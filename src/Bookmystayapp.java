import java.util.*;

public class Main {

    static class BookingRequest {
        String guestName;
        String roomType;

        public BookingRequest(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }
    }

    static class BookingSystem {
        private Map<String, Integer> inventory = new HashMap<>();

        public BookingSystem() {
            inventory.put("Single", 1);
        }

        public synchronized void processBooking(BookingRequest request) {
            int available = inventory.getOrDefault(request.roomType, 0);

            if (available > 0) {
                inventory.put(request.roomType, available - 1);
                System.out.println(Thread.currentThread().getName() +
                        " booked room for " + request.guestName);
            } else {
                System.out.println(Thread.currentThread().getName() +
                        " failed for " + request.guestName + " (No rooms)");
            }
        }
    }

    static class BookingProcessor implements Runnable {
        private Queue<BookingRequest> queue;
        private BookingSystem system;

        public BookingProcessor(Queue<BookingRequest> queue, BookingSystem system) {
            this.queue = queue;
            this.system = system;
        }

        @Override
        public void run() {
            while (true) {
                BookingRequest request;

                synchronized (queue) {
                    if (queue.isEmpty()) break;
                    request = queue.poll();
                }

                system.processBooking(request);
            }
        }
    }

    public static void main(String[] args) {

        Queue<BookingRequest> queue = new LinkedList<>();

        queue.add(new BookingRequest("John", "Single"));
        queue.add(new BookingRequest("Alice", "Single"));
        queue.add(new BookingRequest("David", "Single"));

        BookingSystem system = new BookingSystem();

        Thread t1 = new Thread(new BookingProcessor(queue, system));
        Thread t2 = new Thread(new BookingProcessor(queue, system));

        t1.start();
        t2.start();
    }
}