import java.util.Scanner;

abstract class Vehicle {
    protected String brand;
    protected int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    abstract void start();
}

class Car extends Vehicle {
    private int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    void start() {
        System.out.println("Car starts with a key or push button.");
    }

    void showCarDetails() {
        displayInfo();
        System.out.println("Number of doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    @Override
    void start() {
        System.out.println("Bike starts with kick or self-start.");
    }

    void showBikeDetails() {
        displayInfo();
        System.out.println("Has gear: " + hasGear);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Vehicle Management System =====");

        System.out.print("Enter Car Brand: ");
        String carBrand = sc.nextLine();

        System.out.print("Enter Car Speed: ");
        int carSpeed = sc.nextInt();

        System.out.print("Enter Number of Doors: ");
        int doors = sc.nextInt();
        sc.nextLine();

        System.out.print("\nEnter Bike Brand: ");
        String bikeBrand = sc.nextLine();

        System.out.print("Enter Bike Speed: ");
        int bikeSpeed = sc.nextInt();

        System.out.print("Does bike have gear? (true/false): ");
        boolean hasGear = sc.nextBoolean();

        Car car = new Car(carBrand, carSpeed, doors);
        Bike bike = new Bike(bikeBrand, bikeSpeed, hasGear);

        System.out.println("\n----- Car Details -----");
        car.start();
        car.showCarDetails();

        System.out.println("\n----- Bike Details -----");
        bike.start();
        bike.showBikeDetails();

        System.out.println("\n----- Polymorphism Demo -----");

        Vehicle v;

        v = car;
        v.start();

        v = bike;
        v.start();

        sc.close();
    }
}