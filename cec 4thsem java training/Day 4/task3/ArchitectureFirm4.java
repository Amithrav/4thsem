// ============================================
// SINGLE FILE: ArchitectureFirm.java
// ============================================

package task3;

import java.util.ArrayList;
import java.util.List;

// Abstract class - Shape (The Blueprint/Contract)
abstract class Shape {

    String color;

    // Constructor
    public Shape(String color) {
        this.color = color;
    }

    // Abstract methods - CONTRACT
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    public abstract void draw();

    public abstract String getDescription();

    // Concrete method - inherited by all
    public void displayInfo() {
        System.out.println("Description : " + getDescription());
        System.out.println("Color       : " + color);
        System.out.println("Area        : " + calculateArea());
        System.out.println("Perimeter   : " + calculatePerimeter());
        draw();
    }
}

// --------------------------------------------

// Concrete Class 1 - Circle
class Circle extends Shape {

    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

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
class Triangle extends Shape {

    double base, height;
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
class Rectangle extends Shape {

    double length, width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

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

// Concrete Class 4 - Square
class Square extends Shape {

    double side;

    public Square(String color, double side) {
        super(color);
        this.side = side;
    }

    @Override
    public String getDescription() {
        return "Square with side " + side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " Square:");
        System.out.println("  ********  ");
        System.out.println("  *      *  ");
        System.out.println("  *      *  ");
        System.out.println("  ********  ");
    }
}

// --------------------------------------------

// Main class
public class ArchitectureFirm4 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   ARCHITECTURE FIRM - TASK 3.4          ");
        System.out.println("   The Blueprint Array — List<Shape>      ");
        System.out.println("==========================================\n");

        // ✅ Task 3.4 - List<Shape> holds ALL shape types
        List<Shape> shapes = new ArrayList<>();

        // Add one of every shape
        shapes.add(new Circle("Blue", 7.0));
        shapes.add(new Triangle("Red", 6.0, 4.0, 5.0, 5.0, 6.0));
        shapes.add(new Rectangle("Green", 8.0, 4.0));
        shapes.add(new Square("Yellow", 5.0));

        // ✅ Print Description and Area of each shape
        System.out.println("==========================================");
        System.out.println("     DESCRIPTION & AREA — ALL SHAPES     ");
        System.out.println("==========================================\n");

        for (Shape shape : shapes) {
            System.out.println("→ Description : " + shape.getDescription());
            System.out.println("  Area        : " + shape.calculateArea());
            System.out.println();
        }

        // ✅ Full details of each shape
        System.out.println("==========================================");
        System.out.println("        FULL DETAILS — ALL SHAPES        ");
        System.out.println("==========================================\n");

        for (Shape shape : shapes) {
            System.out.println("------------------------------------------");
            shape.displayInfo();
            System.out.println();
        }

        // ✅ Summary Table
        System.out.println("==========================================");
        System.out.println("           SUMMARY TABLE                 ");
        System.out.println("==========================================");
        System.out.printf("%-45s %-10s %-10s%n",
                "Description", "Area", "Perimeter");
        System.out.println("------------------------------------------");

        for (Shape shape : shapes) {
            System.out.printf("%-45s %-10.2f %-10.2f%n",
                    shape.getDescription(),
                    shape.calculateArea(),
                    shape.calculatePerimeter());
        }

        // ✅ Total Area Calculation
        System.out.println("------------------------------------------");
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        System.out.printf("%-45s %-10.2f%n", "TOTAL AREA", totalArea);
        System.out.println("==========================================");
    }
}