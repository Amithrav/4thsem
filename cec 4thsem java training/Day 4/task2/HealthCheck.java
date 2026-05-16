// Base class (renamed public class)
public class HealthCheck {
    // returns a health-status string
    public String checkHealth() {
        return "Normal";
    }

    public void speak() {
        System.out.println("Animal speaks: ...");
    }
}

// Cat extends HealthCheck (inherits checkHealth unchanged)
class Cat extends HealthCheck {
    @Override
    public void speak() {
        System.out.println("Cat meows: Meow!");
    }
}

// Tiger extends Cat and overrides checkHealth to provide specialized state
class Tiger extends Cat {
    @Override
    public void speak() {
        super.speak();
        System.out.println("TIGER ROARS!");
    }

    @Override
    public String checkHealth() {
        return "Danger: High Heart Rate";
    }
}

// Demo class
class HealthCheckDemo {
    public static void main(String[] args) {
        HealthCheck generic = new HealthCheck();
        HealthCheck catAsHealth = new Cat();
        HealthCheck tigerAsHealth = new Tiger();
        Tiger realTiger = new Tiger();

        System.out.println("HealthCheck (animal) health: " + generic.checkHealth()); // Normal
        System.out.println("Cat health: " + catAsHealth.checkHealth()); // Normal (inherited)
        System.out.println("Tiger health: " + tigerAsHealth.checkHealth()); // Danger: High Heart Rate
        System.out.println("Real tiger health: " + realTiger.checkHealth()); // Danger: High Heart Rate

        // Also demonstrate speak behavior
        generic.speak();
        catAsHealth.speak();
        tigerAsHealth.speak();
    }
}