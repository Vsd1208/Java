/*Polymorphism-based Question
Q: Create a Student class with a method displayDetails(). Override this method in subclasses EngineeringStudent, MedicalStudent, and ArtsStudent to display details relevant to each stream. Write a program where a single Student reference is used to point to different student objects and demonstrate runtime polymorphism.*/
class Student {
    void displayDetails() {
        System.out.println("Student details");
    }
}
class EngineeringStudent extends Student {
    @Override
    void displayDetails() {
        System.out.println("Engineering Student: Specialization - Computer Science");
    }
}
class MedicalStudent extends Student {
    @Override
    void displayDetails() {
        System.out.println("Medical Student: Specialization - Cardiology");
    }
}
class ArtsStudent extends Student {
    @Override
    void displayDetails() {
        System.out.println("Arts Student: Specialization - Literature");
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Student s;
        s = new EngineeringStudent();
        s.displayDetails();
        s = new MedicalStudent();
        s.displayDetails();
        s = new ArtsStudent();
        s.displayDetails();
    }
}
