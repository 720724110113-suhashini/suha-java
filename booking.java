
import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor
    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    // Copy constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    // Getter methods
    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return services.clone();
    }

    // Display method
    void display() {
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
    }

    public static void main(String[] args) {

        String[] myServices = {"Spa", "Breakfast"};

        Booking b1 = new Booking("Rahamath", 101, myServices);

        // Create copy
        Booking b2 = new Booking(b1);

        // Change original array
        myServices[0] = "Gym";

        // Change getter array
        String[] result = b1.getServices();
        result[1] = "Swimming";

        System.out.println("Original Booking:");
        b1.display();

        System.out.println("Copied Booking:");
        b2.display();
    }
}
