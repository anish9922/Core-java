package StreamAPI;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Aarav", "IT", 85000),
                new Employee("Priya", "HR", 60000),
                new Employee("Rohan", "IT", 95000),
                new Employee("Sneha", "Finance", 72000)
        );

        List<String> highEarners = employees.stream()
                .filter(emp -> emp.salary > 70000)
                .map(emp -> emp.name)
                .sorted()
                .collect(Collectors.toList());

        System.out.println(highEarners);
    }
}

class Employee {
    String name;
    String department;
    double salary;

    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}