class Vehicle {
    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }
    protected double calculateMileage() {
        return 0;
    }
    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }
}
class PetrolCar extends Vehicle {
    public void startEngine() {
        System.out.println("Petrol engine started");
    }
    public double calculateMileage() {
        return 18.5;
    }
    public void displayVehicleDetails() {
        System.out.println("Petrol Car Mileage: " + calculateMileage() + " km/litre");
    }
}
class ElectricCar extends Vehicle {
    public void startEngine() {
        System.out.println("Electric motor activated");
    }
    public double calculateMileage() {
        return 8.5;
    }
    public void displayVehicleDetails() {
        System.out.println("Electric Car Mileage: " + calculateMileage() + " km/kWh");
    }
}
class HybridCar extends Vehicle {
    public void startEngine() {
        System.out.println("Hybrid engine started");
    }
    public double calculateMileage() {
        return 22.5;
    }
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car Mileage: " + calculateMileage() + " km/litre");
    }
}
public class overRiding5 {
    public static void main(String[] args) {
        Vehicle v;
        v = new PetrolCar();
        v.startEngine();
        v.displayVehicleDetails();
        v = new ElectricCar();
        v.startEngine();
        v.displayVehicleDetails();
        v = new HybridCar();
        v.startEngine();
        v.displayVehicleDetails();
    }
}
