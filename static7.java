class Vehicle {
    String registrationNumber;
    String vehicleType;
    static int totalVehicles = 0;
    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }
    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }
    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equals(v2.vehicleType);
    }
    static void displayTotalVehicles() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}
public class static7 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        Vehicle.displayTotalVehicles();
        System.out.println("Are v1 and v2 in the same category? " + Vehicle.compareCategory(v1, v2));
        System.out.println("Are v1 and v3 in the same category? " + Vehicle.compareCategory(v1, v3));
    }
}
