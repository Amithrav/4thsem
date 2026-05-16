package task3;

// ============================================
// SINGLE FILE: ArchitectureFirm.java
// ============================================

// Abstract class - Shape (The Blueprint/Contract)
abstract class Shape {

    String color;

    // Constructor
    public Shape(String color) {
        this.color = color;
    }

    // Abstract methods - CONTRACT that subclass MUST fulfill
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    public abstract void draw();

    // Concrete method - inherited by all subclasses
    public void displayInfo() {
        System.out.println("Shape Color : " + color);
        System.out.println("Area        : " + calculateArea());
        System.out.println("Perimeter   : " + calculatePerimeter());
        draw();
    }
}

// --------------------------------------------

// Concrete Class - Triangle (fulfills the contract)
class Triangle extends Shape {

    double base;
    double height;
    double side1, side2, side3;

    // Constructor
    public Triangle(String color, double base, double height,
            double side1, double side2, double side3) {
        super(color);
        this.base = base;
        this.height = height;
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // ✅ Contract fulfilled - calculateArea()
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    // ✅ Contract fulfilled - calculatePerimeter()
    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }

    // ✅ Contract fulfilled - draw()
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " Triangle:");
        System.out.println("        *        ");
        System.out.println("       * *       ");
        System.out.println("      *   *      ");
        System.out.println("     *     *     ");
        System.out.println("    *       *    ");
        System.out.println("   ***********   ");
    }
}

// --------------------------------------------

// Concrete Class - Circle (for comparison)
class Circle extends Shape {

    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    // ✅ Contract fulfilled - calculateArea()
    @Override
    public double calculateArea() {
        return 3.14 * radius * radius;
    }

    // ✅ Contract fulfilled - calculatePerimeter()
    @Override
    public double calculatePerimeter() {
        return 2 * 3.14 * radius;
    }

    // ✅ Contract fulfilled - draw()
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " Circle:");
        System.out.println("    ***    ");
        System.out.println("  *     *  ");
        System.out.println(" *       * ");
        System.out.println("  *     *  ");
        System.out.println("    ***    ");
    }
}

// --------------------------------------------

// Main class
public class ArchitectureFirm2 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   ARCHITECTURE FIRM - TASK 3.2          ");
        System.out.println("   Triangle fulfills the Abstract Contract");
        System.out.println("==========================================\n");

        // ✅ Triangle — fulfills all abstract methods
        Shape triangle = new Triangle("Red", 6.0, 4.0, 5.0, 5.0, 6.0);

        System.out.println("---------- TRIANGLE ----------");
        triangle.displayInfo();

        System.out.println();

        // ✅ Circle — fulfills all abstract methods
        Shape circle = new Circle("Blue", 7.0);

        System.out.println("---------- CIRCLE ------------");
        circle.displayInfo();

        System.out.println();

        // ✅ Polymorphism — Shape array
        System.out.println("==========================================");
        System.out.println("       SHAPE ARRAY - POLYMORPHISM        ");
        System.out.println("==========================================\n");

        Shape[] shapes = {
                new Triangle("Green", 8.0, 5.0, 6.0, 7.0, 8.0),
                new Triangle("Yellow", 3.0, 4.0, 3.0, 4.0, 5.0),
                new Circle("Purple", 4.0)
        };

        for (Shape shape : shapes) {
            System.out.println("------------------------------------------");
            shape.displayInfo();
            System.out.println();
        }
    }
}