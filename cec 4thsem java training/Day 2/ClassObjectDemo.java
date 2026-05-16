// FILE: ClassObjectDemo.java
// TOPIC: What is a Class? What is an Object?
// CONCEPT: A class is a blueprint. An object is a real instance built from that blueprint.

// ── CLASS DEFINITION (the blueprint) ─────────────────────
// This defines what every 'Dog' object will have and can do
class Dog {

    // FIELDS: variables that store data for each object
    // These are called 'instance variables' — each Dog has its own
    String name;    // stores the dog's name
    String breed;   // stores the dog's breed
    int age;        // stores the dog's age

    // METHODS: actions the object can perform
    // void means this method doesn't return any value
    void bark() {
        System.out.println(name + " says: Woof! Woof!");
    }

    void showInfo() {
        // 'this.name' refers to the field of THIS specific object
        System.out.println("Name: " + this.name + ", Breed: " + this.breed + ", Age: " + this.age);
    }
}

// ── MAIN CLASS (where we use the blueprint) ─────────────
public class ClassObjectDemo {
    public static void main(String[] args) {

        // 'new Dog()' creates an object (instance) from the Dog blueprint
        // dog1 is a reference variable that POINTS to this object in memory
        Dog dog1 = new Dog();
        dog1.name  = "Bruno";  // Set the field values for dog1
        dog1.breed = "Labrador";
        dog1.age   = 3;

        // Create a SECOND Dog object — completely independent from dog1
        Dog dog2 = new Dog();           
        dog2.name  = "Max";
        dog2.breed = "German Shepherd";
        dog2.age   = 5;

        // Call methods on each object — each has its own data
        dog1.bark();       // Output: Bruno says: Woof! Woof!
        dog2.showInfo();   // Output: Name: Max, Breed: German Shepherd, Age: 5
    }
}