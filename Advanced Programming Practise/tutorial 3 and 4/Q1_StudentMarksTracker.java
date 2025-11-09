import java.util.*;
class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double getAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }
}

public class Q1_StudentMarksTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Alice", new int[]{90, 85, 95}),
            new Student("Bob", new int[]{88, 90, 85}),
            new Student("Charlie", new int[]{92, 91, 90})
        };

        Student top = students[0];
        for (Student s : students) {
            if (s.getAverage() > top.getAverage()) top = s;
        }

        System.out.println("Top student: " + top.name + " with average " + top.getAverage());
    }

}