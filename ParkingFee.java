
class Vehicle {

    String plate;
    String type;
    String ownerName;

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    // Constructor 1
    Vehicle(String plate) {
        this(plate, "Car", "Unknown");
    }

    // Constructor 2
    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    // Constructor 3
    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }

    void display() {
        System.out.println(plate + " " + type + " " + ownerName);
    }
}

class ParkingTicket {

    // Fee for hours
    long calculateFee(int hours) {
        return hours * 2000;
    }

    // Fee for minutes
    long calculateFee(long minutes) {
        return (minutes * 2000) / 60;
    }

    // Fee using entry and exit time
    long calculateFee(long entry, long exit) {
        long minutes = (exit - entry) / 60000;
        return calculateFee(minutes);
    }

    // Fee using discount code
    long calculateFee(int hours, String code) {

        long fee = calculateFee(hours);

        if (code.equals("STUDENT")) {
            fee = (fee * 90) / 100;
        }

        return fee;
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car", "Ravi");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus", "Arun");
        Vehicle v5 = new Vehicle(v3);

        System.out.println("Vehicle Details:");

        v1.display();
        v2.display();
        v3.display();
        v4.display();
        v5.display();

        ParkingTicket p = new ParkingTicket();

        System.out.println("\nParking Fees:");

        System.out.println("2 Hours: " + p.calculateFee(2) + " paise");

        System.out.println("120 Minutes: " + p.calculateFee(120L) + " paise");

        System.out.println("Student Discount: " +
                p.calculateFee(2, "STUDENT") + " paise");

        long entry = 1000000L;
        long exit = 11200000L;

        System.out.println("Entry and Exit Fee: " +
                p.calculateFee(entry, exit) + " paise");

        int options = Vehicle.VALET | Vehicle.COVERED;

        System.out.println("Parking Options: " + options);
    }
}
