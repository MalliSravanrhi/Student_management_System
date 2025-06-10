package javaPractice;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Employee {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 28, 50000),
            new Employee("Bob", 35, 75000),
            new Employee("Charlie", 40, 90000),
            new Employee("Diana", 32, 85000),
            new Employee("Eve", 45, 70000)
        );

        // Filter, sort by salary descending, get the top paid
        Optional<Employee> topPaid = employees.stream()
                .filter(e -> e.age > 30)
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary)) // Descending
                .findFirst();

        // Print result
        topPaid.ifPresent(e ->
            System.out.println("Top paid employee (age > 30): " + e.name + ", Salary: " + e.salary)
        );
    }
}

