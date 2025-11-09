//Create a Student class with private fields like studentId, name, and marks. Provide getter and setter methods to control access to these fields. Show how encapsulation ensures data security by validating marks (e.g., marks should not exceed 100). Write a program to update and display student details safely.
// Student class with encapsulation
class Student {
    private int studentId;
    private String name;
    private int marks;

    // Constructor
    public Student(int studentId, String name, int marks) {
        this.studentId = studentId;
        this.name = name;
        setMarks(marks); // use setter for validation
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    // Validation: marks must be 0–100
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Must be between 0 and 100.");
        }
    }

    // Method to display student details
    public void displayDetails() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

// Main class
public class Encapsulation {
    public static void main(String[] args) {
        // Create student object
        Student s1 = new Student(101, "Alice", 85);
        s1.displayDetails();

        // Try updating with valid marks
        s1.setMarks(95);
        System.out.println("\nAfter updating marks:");
        s1.displayDetails();

        // Try updating with invalid marks
        s1.setMarks(120); // validation will stop this
        System.out.println("\nAfter invalid update attempt:");
        s1.displayDetails();
    }
}