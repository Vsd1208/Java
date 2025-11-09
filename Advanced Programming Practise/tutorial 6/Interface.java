//Define an interface DatabaseOperations with methods addStudent(), removeStudent(), and searchStudent(). Implement this interface in a StudentDatabase class that manages student records in an ArrayList. Demonstrate adding, removing, and searching students.
import java.util.*;

interface DatabaseOperations {
    void addStudent(Student s);
    void removeStudent(int id);
    Student searchStudent(int id);
}
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }
}
class StudentDatabase implements DatabaseOperations {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Added: " + s);
    }

    public void removeStudent(int id) {
        students.removeIf(s -> s.id == id);
        System.out.println("Removed student with ID " + id);
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null;
    }
}
public class Interface {
    public static void main(String[] args) {
        StudentDatabase db = new StudentDatabase();
        db.addStudent(new Student(1, "Alice"));
        db.addStudent(new Student(2, "Bob"));
        System.out.println("Search ID 2: " + db.searchStudent(2));
        db.removeStudent(1);
        System.out.println("Search ID 1: " + db.searchStudent(1));
    }
}
