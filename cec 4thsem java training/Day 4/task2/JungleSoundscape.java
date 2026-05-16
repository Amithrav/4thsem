// Base class
class Animal {
    public void speak() {
        System.out.println("Animal speaks: ...");
    }
}

// Dog subclass
class Dog extends Animal {
    @Override
    public void speak() {
        System.out.println("Dog barks: Woof!");
    }
}

// Cat subclass
class Cat extends Animal {
    @Override
    public void speak() {
        System.out.println("Cat meows: Meow!");
    }
}

// Tiger subclass (builds on Cat)
class Tiger extends Cat {
    @Override
    public void speak() {
        super.speak(); // call Cat's speak() first
        System.out.println("TIGER ROARS!");
    }
}

// Public demo class (file name must match this class)
public class JungleSoundscape {
    public static void main(String[] args) {
        Animal[] jungle = { new Dog(), new Cat(), new Tiger() };

        // Use a for loop to make every animal speak
        for (int i = 0; i < jungle.length; i++) {
            jungle[i].speak(); // runtime dispatch: JVM calls the actual object's speak()
        }

        // Equivalent enhanced-for:
        // for (Animal a : jungle) a.speak();
    }
}