import java.util.*;
class Employee {
    int Id;
    String name;
    int age;
    Scanner sc = new Scanner(System.in);
    Employee() {
        Id = sc.nextInt();
        name = sc.next();
        age = sc.nextInt();
    }
    void print() {
        System.out.println("ID: " + Id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
        Employee e1 = new Employee();
    public static void main(String[] args) {
        e1.print();
        Employee e2 = new Employee();
        e2.print();
    }
}
