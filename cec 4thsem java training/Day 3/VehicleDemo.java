/**
 * 🚘 TOPIC: INHERITANCE (All Types of Vehicles)
 * 
 * Parent: Vehicle
 * Children: Car, Bike, Truck, Bus, Airplane
 */

class Vehicle {
    private String brand;
    private String model;

    // 🏗️ Constructor
    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // 🟢 Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    // 🚦 Common methods
    public void startEngine() {
        System.out.println("🔑 Starting engine of " + brand + " " + model + "...");
    }

    public void stopEngine() {
        System.out.println("🛑 Stopping engine of " + brand + " " + model + "...");
    }
}

// 🚗 Car class
class Car extends Vehicle {
    private int doors;

    public Car(String brand, String model, int doors) {
        super(brand, model);
        this.doors = doors;
    }

    public void drive() {
        System.out.println("🚗 Driving " + getModel() + " with " + doors + " doors.");
    }
}

// 🏍️ Bike class
class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, String model, boolean hasGear) {
        super(brand, model);
        this.hasGear = hasGear;
    }

    public void ride() {
        System.out.println("🏍️ Riding " + getModel() + (hasGear ? " with gears." : " without gears."));
    }
}

// 🚚 Truck class
class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String brand, String model, double loadCapacity) {
        super(brand, model);
        this.loadCapacity = loadCapacity;
    }

    public void carryLoad() {
        System.out.println("🚚 Carrying load of " + loadCapacity + " tons.");
    }
}

// 🚌 Bus class
class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String brand, String model, int passengerCapacity) {
        super(brand, model);
        this.passengerCapacity = passengerCapacity;
    }

    public void transportPassengers() {
        System.out.println("🚌 Transporting " + passengerCapacity + " passengers.");
    }
}

// ✈️ Airplane class
class Airplane extends Vehicle {
    private int engines;

    public Airplane(String brand, String model, int engines) {
        super(brand, model);
        this.engines = engines;
    }

    public void fly() {
        System.out.println("✈️ Flying " + getModel() + " with " + engines + " engines.");
    }
}

// 🚀 Main class
public class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car("Tesla", "Model S", 4);
        Bike bike = new Bike("Yamaha", "R15", true);
        Truck truck = new Truck("Volvo", "FH16", 25);
        Bus bus = new Bus("Tata", "Starbus", 50);
        Airplane plane = new Airplane("Airbus", "A320", 2);

        // Parent methods
        car.startEngine();
        bike.startEngine();

        // Child-specific methods
        car.drive();
        bike.ride();
        truck.carryLoad();
        bus.transportPassengers();
        plane.fly();

        System.out.println(
                "\n💡 CONCLUSION: Inheritance lets us reuse Vehicle features and add unique ones for each type!");
    }
}
