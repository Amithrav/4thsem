public class GeometryEngine3 {

    // Task 1.3 - Log Shape: Name first, then Area → "Square: 25"
    public void logShape(String name, int area) {
        System.out.println(name + ": " + area);
    }

    // Task 1.3 - Log Shape: Area first, then Name → "25: Square"
    public void logShape(int area, String name) {
        System.out.println(area + ": " + name);
    }

    public static void main(String[] args) {

        GeometryEngine3 engine = new GeometryEngine3();

        // String first → calls logShape(String name, int area)
        engine.logShape("Square", 25); // Output: Square: 25

        // int first → calls logShape(int area, String name)
        engine.logShape(25, "Square"); // Output: 25: Square

        // More examples
        engine.logShape("Rectangle", 24); // Output: Rectangle: 24
        engine.logShape(24, "Rectangle"); // Output: 24: Rectangle

        engine.logShape("Circle", 153); // Output: Circle: 153
        engine.logShape(153, "Circle"); // Output: 153: Circle
    }
}