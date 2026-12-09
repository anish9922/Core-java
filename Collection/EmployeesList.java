package Collection;
import java.util.ArrayList;
import java.util.Collections;

public class EmployeesList {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> employees = new ArrayList<>();

        // Add employee names
        employees.add("Dinesh");
        employees.add("Rohit");
        employees.add("Anjali");
        employees.add("Vaishnavi");

        // Display all employees
        System.out.println("All Employees:");
        System.out.println(employees);

        // Add a new employee at a specific position
        employees.add(2, "Amit");
        System.out.println("\nAfter Adding Amit at Position 2:");
        System.out.println(employees);

        // Update an employee's name
        employees.set(1, "Rahul");
        System.out.println("\nAfter Updating Rohit to Rahul:");
        System.out.println(employees);

        // Remove an employee
        employees.remove("Dinesh");
        System.out.println("\nAfter Removing Dinesh:");
        System.out.println(employees);

        // Search for an employee
        String searchName = "Anjali";

        if (employees.contains(searchName)) {
            System.out.println("\n" + searchName + " is found.");
        } else {
            System.out.println("\n" + searchName + " is not found.");
        }

        // Display total number of employees
        System.out.println("\nTotal Employees: " + employees.size());

        // Sort employees alphabetically
        Collections.sort(employees);
        System.out.println("\nEmployees Sorted Alphabetically:");
        System.out.println(employees);

        // Display employees whose names start with "A"
        System.out.println("\nEmployees Starting With 'A':");

        for (String employee : employees) {
            if (employee.startsWith("A")) {
                System.out.println(employee);
            }
        }
    }
}