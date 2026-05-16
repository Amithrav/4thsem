

class Device {

    private String color = "Black";

    public String getColor() {
        return color;
    }

    void showBrand() {

        System.out.println("📱 Generic Device in "
                + color + " color.");
    }
}

// 2. Child Class 1
class Samsung extends Device {

    // Overriding parent method
    @Override
    void showBrand() {

        System.out.println("📱 Samsung Galaxy in Silver color ✨");
    }
}

// 3. Child Class 2
class Apple extends Device {

    // Overriding parent method
    @Override
    void showBrand() {

        System.out.println("📱 Apple iPhone in Space Black 🍎");
    }
}

// Main Class
public class Overriding {

    public static void main(String[] args) {

        System.out.println("--- 📱 DEVICE BRAND SYSTEM ---");

        // Parent reference → Child objects
        Device d1 = new Samsung();

        Device d2 = new Apple();

        // Calls overridden methods
        d1.showBrand();

        d2.showBrand();

        System.out.println("\n💡 LESSON:");
        System.out.println("Method Overriding lets child classes");
        System.out.println("give their own version of a parent's method.");
    }
}