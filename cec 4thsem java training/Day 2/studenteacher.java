
class Teacher {
    String name;
    String subject;
    int experience;  

    void teach() {
        System.out.println(name + " is teaching " + subject + ".");
    }

    void showInfo() {
        System.out.println("Teacher: " + name + ", Subject: " + subject + ", Experience: " + experience + " years");
    }
}

class Student {
    String name;
    int rollNo;
    String course;

    void study() {
        System.out.println(name + " is studying " + course + ".");
    }

    void showInfo() {
        System.out.println("Student: " + name + ", Roll No: " + rollNo + ", Course: " + course);
    }
}

public class studenteacher{
    public static void main(String[] args) {

        Teacher t1 = new Teacher();
        t1.name = "Mrs. Anita";
        t1.subject = "Mathematics";
        t1.experience = 10;

        Student s1 = new Student();
        s1.name = "Amith";
        s1.rollNo = 101;
        s1.course = "Computer Science";

     
        t1.teach();       
        t1.showInfo();    

        s1.study(); 
        s1.showInfo();  
    }
}
