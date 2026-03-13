abstract class Hotel {
    abstract void showDetails();
}
class Room extends Hotel {
    String roomType;
    int price;
    Room(String roomType, int price) {
        this.roomType = roomType;
        this.price = price;
    }
    void showDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: " + price);
    }
}
class Booking extends Room {
    String customerName;

    Booking(String roomType, int price, String customerName) {
        super(roomType, price);
        this.customerName = customerName;
    }
    void showDetails() {
        System.out.println("Customer Name: " + customerName);
        super.showDetails();
    }
}
public class Bookmystayapp {
    public static void main(String[] args) {
        Booking b = new Booking("Deluxe", 3000, "Hariharan");
        b.showDetails();
    }
}