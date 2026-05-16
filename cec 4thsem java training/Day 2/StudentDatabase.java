// FILE: StudentDatabase.java
// TOPIC: Class and Object Example — Student Database
// CONCEPT: A class defines the structure (blueprint). 
//          Objects are actual students with their own data.

// ── CLASS DEFINITION (the blueprint) ────────────────
class Student {

    // FIELDS: instance variables (each student has their own values)
    String name; // student's name
    int rollNumber; // unique roll number
    String course; // enrolled course
    double gpa; // grade point average

    // METHODS: actions the student object can perform
    void showInfo() {
        System.out.println("Name: " + this.name +
                ", Roll No: " + this.rollNumber +
                ", Course: " + this.course +
                ", GPA: " + this.gpa);
    }

    void updateGPA(double newGPA) {
        this.gpa = newGPA;
        System.out.println(name + "'s GPA updated to: " + this.gpa);
    }
}

// ── MAIN CLASS (where we use the blueprint) ─────────
public class StudentDatabase {
    public static void main(String[] args) {

        // Create first student object
        Student s1 = new Student();
        s1.name = "Amith";
        s1.rollNumber = 101;
        s1.course = "Computer Science";
        s1.gpa = 8.5;

        // Create second student object
        Student s2 = new Student();
        s2.name = "Dhanu";
        s2.rollNumber = 102;
        s2.course = "Mechanical Engineering";
        s2.gpa = 7.9;

        // Display student info
        s1.showInfo(); // Output: Name: Amith, Roll No: 101, Course: Computer Science, GPA: 8.5
        s2.showInfo(); // Output: Name: Dhanu, Roll No: 102, Course: Mechanical Engineering, GPA: 7.9

        // Update GPA for one student
        s2.updateGPA(8.2); // Output: Dhanu's GPA updated to: 8.2
    }
}
