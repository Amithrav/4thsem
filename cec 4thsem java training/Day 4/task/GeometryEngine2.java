public class GeometryEngine2 {

    // Task 1.2 - Circle Area (double - high precision)
    public double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    // Task 1.2 - Triangle Area (float - single precision)
    public float calculateArea(float base, float height) {
        return (base * height) / 2;
    }

    public static void main(String[] args) {

        GeometryEngine2 engine = new GeometryEngine2();

        // Circle: double argument → calls calculateArea(double radius)
        double circleArea = engine.calculateArea(7.0);
        System.out.println("Circle Area (radius=7.0): " + circleArea); // Output: 153.86

        // Triangle: float arguments → calls calculateArea(float base, float height)
        float triangleArea = engine.calculateArea(6.0f, 4.0f);
        System.out.println("Triangle Area (base=6, height=4): " + triangleArea); // Output: 12.0
    }
}