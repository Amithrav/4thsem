/**
 * 🐾 SIMPLE ENGLISH EXPLANATION:
 * This program shows how one method name 'showAnimal' can do different things.
 * Just like the word "play" means different things for a dog, cat, or bird,
 * this class has one 'showAnimal' name that can display different animal info
 * depending on what you give it.
 * 
 * In Java, this is called "METHOD OVERLOADING".
 */

/**
 * 🧮 Topic: Method Overloading (Compile-time Polymorphism)
 * 
 * Concept: Multiple methods in the SAME class with the SAME name
 * but DIFFERENT parameter lists. The compiler decides which one to call
 * based on the arguments passed.
 */
public class AnimalDemo {

    // Overload 1: Accepts one String (animal name)
    // Use case: Show basic animal name
    public void showAnimal(String name) {
        System.out.println("Animal: " + name);
    }

    // Overload 2: Accepts name and sound
    // Rule: Different NUMBER of parameters
    public void showAnimal(String name, String sound) {
        System.out.println(name + " makes sound: " + sound);
    }

    // Overload 3: Accepts name and age
    // Rule: Different TYPE of parameters (int vs String)
    public void showAnimal(String name, int age) {
        System.out.println(name + " is " + age + " years old.");
    }

    // Overload 4: Accepts name, sound, and habitat
    // Rule: Different NUMBER of parameters again
    public void showAnimal(String name, String sound, String habitat) {
        System.out.println(name + " lives in " + habitat + " and says " + sound);
    }

    /*
     * ⚠️ Reminder:
     * You CANNOT overload by changing ONLY the return type.
     * Parameters MUST be different.
     */

    public static void main(String[] args) {
        // Create an object to access the methods
        AnimalDemo demo = new AnimalDemo();

        // 1. Calling the single-name version
        demo.showAnimal("Dog");

        // 2. Calling the name + sound version
        demo.showAnimal("Cat", "Meow");

        // 3. Calling the name + age version
        demo.showAnimal("Elephant", 10);

        // 4. Calling the name + sound + habitat version
        demo.showAnimal("Lion", "Roar", "Savannah");

        // 🚀 SUMMARY: Method Overloading lets us use the same method name
        // for similar actions with different kinds of data.
    }
}
