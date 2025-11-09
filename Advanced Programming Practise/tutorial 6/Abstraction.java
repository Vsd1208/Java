/*3. Abstraction-based Question
Q: Define an abstract class StudentRecord with abstract methods like calculateGrade() and displayRecord(). Create concrete classes like RegularStudent and DistanceLearningStudent that provide implementations. Demonstrate how abstraction allows a standard template while still allowing flexibility in implementation.*/
abstract class StudentRecord {
    String name;
    int marks;

    StudentRecord(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
    abstract String calculateGrade();
    abstract void displayRecord();
}
class RegularStudent extends StudentRecord {

    RegularStudent(String name, int marks) {
        super(name, marks);
    }

    @Override
    String calculateGrade() {
        if (marks >= 85) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 50) return "C";
        else return "F";
    }

    @Override
    void displayRecord() {
        System.out.println("\nRegular Student Record:");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}
class DistanceLearningStudent extends StudentRecord {

    DistanceLearningStudent(String name, int marks) {
        super(name, marks);
    }

    @Override
    String calculateGrade() {
        // Different grading scheme
        if (marks >= 90) return "Distinction";
        else if (marks >= 60) return "Pass";
        else return "Fail";
    }

    @Override
    void displayRecord() {
        System.out.println("\nDistance Learning Student Record:");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + calculateGrade());
    }
}
public class Abstraction {
    public static void main(String[] args) {
        // Abstract class reference
        StudentRecord s1 = new RegularStudent("Alice", 78);
        StudentRecord s2 = new DistanceLearningStudent("Bob", 65);

        s1.displayRecord();
        s2.displayRecord();
    }
}
