// Base class
class Animal {
    public void speak() {
        System.out.println("Animal speaks: ...");
    }
}

// Cat subclass renamed to SpecializedSpecies
public class SpecializedSpecies extends Animal {
    @Override
    public void speak() {
        System.out.println("Cat meows: Meow!");
    }

    // Demo
    public static void main(String[] args) {
        Animal generic = new Animal();
        Animal catAsAnimal = new SpecializedSpecies();
        SpecializedSpecies realCat = new SpecializedSpecies();

        generic.speak(); // Animal speaks: ...
        catAsAnimal.speak(); // Cat meows: Meow!
        realCat.speak(); // Cat meows: Meow!
    }
}