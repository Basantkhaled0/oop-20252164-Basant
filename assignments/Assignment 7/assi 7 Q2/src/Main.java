
import java.util.Scanner;

class Employee {

    // a) Instance variables
    private String employeeName;
    private String employeeID;
    private double salary;

    // b) Parameterized constructor
    public Employee(String employeeName, String employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    // b) Unparameterized constructor
    public Employee() {
        employeeName = "Unknown";
        employeeID = "000";
        salary = 0.0;
    }

    // c) Increase salary
    public void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    // d) Check high salary
    public boolean isHighSalary() {
        return salary > 10000;
    }

    // e) Getters
    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}


// Test program
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // f) Read number of employees
        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        // Create array of Employee objects
        Employee[] employees = new Employee[n];

        // Read employees information
        for (int i = 0; i < n; i++) {

            System.out.println("Enter information for employee " + (i + 1));

            System.out.print("Enter name: ");
            String name = input.next();

            System.out.print("Enter ID: ");
            String id = input.next();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }

        // Display employees information
        for (int i = 0; i < n; i++) {

            System.out.println("Employee " + (i + 1));

            System.out.println("Name: " + employees[i].getEmployeeName());
            System.out.println("ID: " + employees[i].getEmployeeID());
            System.out.println("Salary: " + employees[i].getSalary());

            System.out.println("High Salary: " + employees[i].isHighSalary());
        }

    }
}
