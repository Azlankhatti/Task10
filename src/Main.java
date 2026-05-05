import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
                new Employee(1, "Ali", 50000),
                new Employee(2, "Ahmed", 70000),
                new Employee(3, "Hanan", 40000),
                new Employee(4, "Irshad", 90000)
        );

        // 1. Filter (salary > 50000)
        List<Employee> filtered = list.stream()
                .filter(e -> e.salary > 50000)
                .collect(Collectors.toList());

        System.out.println("Filtered Employees:");
        filtered.forEach(e -> System.out.println(e.name));

        // 2. Map (get names only)
        List<String> names = list.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());

        System.out.println("Employee Names:");
        names.forEach(System.out::println);

        // 3. Aggregate (average salary)
        double avgSalary = list.stream()
                .mapToDouble(e -> e.salary)
                .average()
                .orElse(0);

        System.out.println("Average Salary: " + avgSalary);

        // 4. Optional Example
        Optional<Employee> highSalary = list.stream()
                .filter(e -> e.salary > 80000)
                .findFirst();

        if (highSalary.isPresent()) {
            System.out.println("High Salary Employee: " + highSalary.get().name);
        } else {
            System.out.println("No employee found");
        }
    }
}