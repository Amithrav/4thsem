public class GeometryEngine4 {

    // Task 1.1 - Original Square Area (returns int)
    public int calculateArea(int side) {
        return side * side;
    }

    // Task 1.4 - Overloaded with different parameter type
    // (returns double)
    public double calculateArea(double side) {
        return side * side;
    }

    public static void main(String[] args) {
        GeometryEngine4 engine = new GeometryEngine4();

        // Which method should Java call here?
        // Java has NO way to decide — hence the error
        engine.calculateArea(5); // ❓ int version? or double version?
    }
}