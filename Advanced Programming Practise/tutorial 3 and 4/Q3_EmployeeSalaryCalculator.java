import java.util.*;
class Employee {
    int id;
    String name;
    double[] salaries;

    Employee(int id, String name, double[] salaries) {
        this.id = id;
        this.name = name;
        this.salaries = salaries;
    }

    double totalSalary() {
        double sum = 0;
        for (double s : salaries) sum += s;
        return sum;
    }
}

public class Q3_EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee(1, "Raj", new double[]{80000, 75000, 78000, 79000, 81000, 87000}),
            new Employee(2, "Simran", new double[]{70000, 72000, 71000, 73000, 74000, 75000}),
            new Employee(3, "Amit", new double[]{85000, 86000, 87000, 88000, 89000, 90000})
        };

        Employee top = employees[0];
        for (Employee e : employees) {
            if (e.totalSalary() > top.totalSalary()) top = e;
        }

        System.out.println("Top earner: " + top.name + " with total " + top.totalSalary());
    }
}