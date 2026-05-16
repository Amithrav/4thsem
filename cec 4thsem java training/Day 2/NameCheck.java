// FILE: NameCheck.java
// TOPIC: For Loop with if condition
// PURPOSE: Print names only if they contain 'A'

public class NameCheck {
    public static void main(String[] args) {
        
        // Array of names to test
        String[] names = {"Amith", "Shridhu", "Dayu", "Jeevan", "Dhanu"};

        // Loop through each name
        for (int i = 0; i < names.length; i++) {
            String name = names[i];

            // Check if name contains 'A' (case-sensitive)
            if (name.contains("A")) {
                System.out.println("Name with A: " + name);
            }
            // If no 'A', nothing is printed
        }
    }
}
