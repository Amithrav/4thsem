// Base class
public class Animal {
    public void speak() {
        System.out.println("Animal speaks: ...");
    }
}

// Subclass that overrides speak()
class Cat extends Animal {
    @Override
    public void speak() {
        System.out.println("Cat meows: Meow!");
    }
}

// Demo
class AnimalCatExample {
    public static void main(String[] args) {
        Animal generic = new Animal();
        Animal catAsAnimal = new Cat();
        Cat realCat = new Cat();

        generic.speak(); // prints "Animal speaks: ..."
        catAsAnimal.speak(); // prints "Cat meows: Meow!" (overridden)
        realCat.speak(); // prints "Cat meows: Meow!"
    }
}