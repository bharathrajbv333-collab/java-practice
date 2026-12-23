// Base class
class Vehicle {
    protected String brand;
    protected int maxSpeed;

    public Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }

    public void start() {
        System.out.println(brand + " vehicle is starting.");
    }

    public void displaySpecs() {
        System.out.println("Brand: " + brand + " | Max Speed: " + maxSpeed + " km/h");
    }
}

// Subclass 1: Car
class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, int maxSpeed, int numberOfDoors) {
        super(brand, maxSpeed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void start() {
        System.out.println(brand + " car starts with a push button.");
    }

    @Override
    public void displaySpecs() {
        super.displaySpecs();
        System.out.println("Type: Car | Doors: " + numberOfDoors);
    }
}

// Subclass 2: Bike
class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, int maxSpeed, boolean hasGear) {
        super(brand, maxSpeed);
        this.hasGear = hasGear;
    }

    @Override
    public void start() {
        System.out.println(brand + " bike starts with an electric self-start.");
    }

    @Override
    public void displaySpecs() {
        super.displaySpecs();
        System.out.println("Type: Bike | Has Gear: " + (hasGear ? "Yes" : "No"));
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        // Polymorphism: Vehicle reference holding subclass objects
        Vehicle v1 = new Car("Hyundai i20", 180, 4);
        Vehicle v2 = new Bike("Yamaha MT-15", 130, true);

        System.out.println("=== Car Details ===");
        v1.start();
        v1.displaySpecs();

        System.out.println("\n=== Bike Details ===");
        v2.start();
        v2.displaySpecs();
    }
}
