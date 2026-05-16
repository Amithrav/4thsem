public class GeometryEngine1 {

    // Task 1.1 - Square Area (1 input)
    public int calculateArea(int side) {
        return side * side;
    }

    // Task 1.1 - Rectangle Area (2 inputs)
    public int calculateArea(int length, int width) {
        return length * width;
    }

    public static void main(String[] args) {

        GeometryEngine1 engine = new GeometryEngine1();

        // Square: 1 argument → calls calculateArea(int side)
        int squareArea = engine.calculateArea(5);
        System.out.println("Square Area (side=5): " + squareArea); // Output: 25

        // Rectangle: 2 arguments → calls calculateArea(int length, int width)
        int rectangleArea = engine.calculateArea(4, 6);
        System.out.println("Rectangle Area (4x6): " + rectangleArea); // Output: 24
    }
}