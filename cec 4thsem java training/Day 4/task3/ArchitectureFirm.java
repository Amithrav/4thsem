// ============================================
// SINGLE FILE: ArchitectureFirm.java
// ============================================

package task3;

// Abstract class - Shape (The Blueprint)
abstract class Shape {

    String color;

    // Constructor
    public Shape(String color) {
        this.color = color;
    }

    // Abstract methods - NO body
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    // Concrete method - HAS body
    public void displayInfo() {
        System.out.println("Shape Color : " + color);
        System.out.println("Area        : " + calculateArea());
        System.out.println("Perimeter   : " + calculatePerimeter());
    }
}

// --------------------------------------------

// Concrete Subclass - Circle
class Circle extends Shape {

    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return 3.14 * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * 3.14 * radius;
    }
}

// --------------------------------------------

// Main class — ONLY this class is public
public class ArchitectureFirm {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   ARCHITECTURE FIRM - TASK 3.1      ");
        System.out.println("======================================\n");

        // ❌ TRAP: Cannot instantiate abstract class
        // Shape s = new Shape("Red"); // COMPILE ERROR

        // ✅ VALID: Concrete subclass
        Shape circle = new Circle("Blue", 7.0);
        circle.displayInfo();

        System.out.println("\n--------------------------------------");
        System.out.println("         THE TRAP - TASK 3.1         ");
        System.out.println("--------------------------------------");
        System.out.println("Attempting : Shape s = new Shape()   ");
        System.out.println("ERROR      : Shape is abstract;      ");
        System.out.println("             cannot be instantiated  ");
    }
}