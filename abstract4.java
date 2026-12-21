abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;
    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }
    abstract void calculateRentalAmount(int days);
    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}
class Car extends Vehicle {
    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    @Override
    void calculateRentalAmount(int days) {
        System.out.println("Car Rental Amount: " + (rentalRate * days));
    }
}
class Bike extends Vehicle {
    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    @Override
    void calculateRentalAmount(int days) {
        System.out.println("Bike Rental Amount: " + (rentalRate * days));
    }
}
public class abstract4 {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN48AB1234", 2000);
        Vehicle v2 = new Bike("TN48CD5678", 500);
        v1.displayDetails();
        v1.calculateRentalAmount(3);
        v2.displayDetails();
        v2.calculateRentalAmount(3);
    }
}