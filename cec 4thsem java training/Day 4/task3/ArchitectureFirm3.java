package task3;

// ============================================
// SINGLE FILE: ArchitectureFirm.java
// ============================================

// ============================================
// STEP 1: BEFORE FIX — Shows the errors
// ============================================

// abstract class Shape {
//     abstract String getDescription(); // ← Adding this NEW method
//                                       // instantly breaks Circle,
//                                       // Triangle, Rectangle ❌
// }

// EXACT ERRORS THROWN BEFORE FIX:
// --------------------------------------------
// error: Circle is not abstract and does not
//        override abstract method
//        getDescription() in Shape
//
// error: Triangle is not abstract and does not
//        override abstract method
//        getDescription() in Shape
//
// error: Rectangle is not abstract and does not
//        override abstract method
//        getDescription() in Shape
// --------------------------------------------

// ============================================
// STEP 2: AFTER FIX — All children updated
// ============================================

// Abstract class - Shape (The Blueprint/Contract)
abstract class Shape {

    String color;

    // Constructor
    public Shape(String color) {
        this.color = color;
    }

    // Existing abstract methods
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    public abstract void draw();

    // Task 3.3 - NEW abstract method added
    // Forces ALL subclasses to implement it
    public abstract String getDescription();

    // Concrete method - inherited by all subclasses
    public void displayInfo() {
        System.out.println("Shape       : " + getDescription()); // uses new method
        System.out.println("Color       : " + color);
        System.out.println("Area        : " + calculateArea());
        System.out.println("Perimeter   : " + calculatePerimeter());
        draw();
    }
}

// --------------------------------------------

// Concrete Class 1 - Circle
// ✅ FIXED: implements getDescription()
class Circle extends Shape {

    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    // ✅ Fix 1 - getDescription() implemented
    @Override
    public String getDescription() {
        return "Circle with radius " + radius;
    }

    @Override
    public double calculateArea() {
        return 3.14 * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * 3.14 * radius;
    }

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

// Concrete Class 2 - Triangle
// ✅ FIXED: implements getDescription()
class Triangle extends Shape {

    double base;
    double height;
    double side1, side2, side3;

    public Triangle(String color, double base, double height,
            double side1, double side2, double side3) {
        super(color);
        this.base = base;
        this.height = height;
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // ✅ Fix 2 - getDescription() implemented
    @Override
    public String getDescription() {
        return "Triangle with base " + base + " and height " + height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }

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

// Concrete Class 3 - Rectangle
// ✅ FIXED: implements getDescription()
class Rectangle extends Shape {

    double length;
    double width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    // ✅ Fix 3 - getDescription() implemented
    @Override
    public String getDescription() {
        return "Rectangle with length " + length + " and width " + width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " Rectangle:");
        System.out.println("  ***********  ");
        System.out.println("  *         *  ");
        System.out.println("  *         *  ");
        System.out.println("  ***********  ");
    }
}

// --------------------------------------------

// Main class
public class ArchitectureFirm3 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   ARCHITECTURE FIRM - TASK 3.3          ");
        System.out.println("   Mandatory Description — All Fixed      ");
        System.out.println("==========================================\n");

        // All 3 shapes fixed and working
        Shape[] shapes = {
                new Circle("Blue", 7.0),
                new Triangle("Red", 6.0, 4.0, 5.0, 5.0, 6.0),
                new Rectangle("Green", 8.0, 4.0)
        };

        for (Shape shape : shapes) {
            System.out.println("------------------------------------------");
            shape.displayInfo();
            System.out.println();
        }

        System.out.println("==========================================");
        System.out.println("     DESCRIPTIONS ONLY                   ");
        System.out.println("==========================================\n");

        for (Shape shape : shapes) {
            System.out.println("→ " + shape.getDescription());
        }
    }
}