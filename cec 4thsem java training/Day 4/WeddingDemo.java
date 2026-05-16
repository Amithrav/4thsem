
// Parent Class
class Person {

    protected String name;

    // Constructor
    public Person(String name) {
        this.name = name;
    }

    // Method to introduce
    public void introduce() {
        System.out.println("Hello, my name is " + name);
    }

    // Common method
    public void role() {
        System.out.println(name + " is a family member.");
    }
}

// Groom Class
class Groom extends Person {

    public Groom(String name) {
        super(name);
    }

    @Override
    public void role() {
        System.out.println(name + " is the Groom.");
    }

    public void welcomeBride() {
        System.out.println(name + " is waiting for the bride.");
    }
}

// Bride Class
class Bride extends Person {

    public Bride(String name) {
        super(name);
    }

    @Override
    public void role() {
        System.out.println(name + " is the Bride.");
    }

    public void welcomeGroom() {
        System.out.println(name + " is ready for the wedding ceremony.");
    }
}

// Wedding Hall Class
class WeddingHall {

    String hallName;

    public WeddingHall(String hallName) {
        this.hallName = hallName;
    }

    public void showHall() {
        System.out.println("Wedding Venue: " + hallName);
    }
}

// Invitation Class
class Invitation {

    public void printInvitation(String groom, String bride) {

        System.out.println("\n================================");
        System.out.println("         WEDDING CARD           ");
        System.out.println("================================");

        System.out.println("      " + groom + " weds " + bride);

        System.out.println("You are cordially invited");
        System.out.println("to attend the wedding ceremony.");

        System.out.println("================================\n");
    }
}

// Main Class
public class WeddingDemo {

    public static void main(String[] args) {

        // Groom Object
        Groom groom = new Groom("Aditya arya");

        // Bride Object
        Bride bride = new Bride("akhila");

        // Wedding Hall
        WeddingHall hall = new WeddingHall("Royal Palace Convention Hall");

        // Invitation
        Invitation card = new Invitation();

        // Hall Details
        hall.showHall();

        System.out.println();

        // Groom Introduction
        groom.introduce();
        groom.role();
        groom.welcomeBride();

        System.out.println();

        // Bride Introduction
        bride.introduce();
        bride.role();
        bride.welcomeGroom();

        // Print Wedding Card
        card.printInvitation(groom.name, bride.name);

        // Final Wedding Message
        System.out.println("Congratulations!");
        System.out.println("Amith weds Akhila");
        System.out.println("Wishing them a happy married life!");
    }
}