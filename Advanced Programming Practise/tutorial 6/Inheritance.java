/*1. Inheritance-based Question
Q: Design a Student base class that stores general student details (ID, name, department). Create subclasses like UndergraduateStudent and PostgraduateStudent that extend Student and add specific details (like semester or thesisTopic). Implement a program that prints details of both types of students using inheritance.*/
import java.util.*;
class Student {
    int id;
    String name;
    String department;

    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}
class UndergraduateStudent extends Student {
    int semester;

    UndergraduateStudent(int id, String name, String department, int semester) {
        super(id, name, department);
        this.semester = semester;
    }

    void displayDetails() {
        System.out.println("\nUndergraduate Student:");
        super.displayDetails();
        System.out.println("Semester: " + semester);
    }
}
class PostgraduateStudent extends Student {
    String thesisTopic;

    PostgraduateStudent(int id, String name, String department, String thesisTopic) {
        super(id, name, department);
        this.thesisTopic = thesisTopic;
    }

    void displayDetails() {
        System.out.println("\nPostgraduate Student:");
        super.displayDetails();
        System.out.println("Thesis Topic: " + thesisTopic);
    }
}
public class Inheritance {
    public static void main(String[] args) {
        UndergraduateStudent ug = new UndergraduateStudent(101, "Alice", "CSE", 5);
        PostgraduateStudent pg = new PostgraduateStudent(201, "Bob", "ECE", "AI in IoT");

        ug.displayDetails();
        pg.displayDetails();
    }
}
