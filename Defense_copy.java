import java.util.Arrays;
class Defense_copy {
    private final String guestName;
    private final int roomNumber;
    private final String[] services;
    Defense_copy(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }
    Defense_copy(Defense_copy b) {
        this.guestName = b.guestName;
        this.roomNumber = b.roomNumber;
        this.services = b.services.clone();
    }
    String getGuestName() {
        return guestName;
    }
    int getRoomNumber() {
        return roomNumber;
    }
    String[] getServices() {
        return services.clone();
    }
    void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
    }
    public static void main(String[] args) {
        String[] original = {"Spa", "Breakfast", "WiFi"};
        Defense_copy b1 = new Defense_copy("Bhavi", 101, original);\
        original[0] = "Swimming";
        String[] copy = b1.getServices();
        copy[1] = "Lunch";
        Defense_copy b2 = new Defense_copy(b1);
        System.out.println("Original Defense_copy:");
        b1.display();
        System.out.println("\nCopied Defense_copy:");
        b2.display();
    }
}

