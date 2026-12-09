class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    // Overloaded method: adds a bonus to the employee's calculated salary.
    public double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId
                + "\nName: " + name
                + "\nBasic Salary: " + basicSalary + " EGP";
    }
}

class Lecturer extends Employee {
    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary,
                    String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getNumberOfCourses() {
        return numberOfCourses;
    }

    public void setNumberOfCourses(int numberOfCourses) {
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000.0);
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Lecturer\n"
                + super.toString()
                + "\nSpecialization: " + specialization
                + "\nNumber of Courses: " + numberOfCourses
                + "\nCalculated Salary: " + calculateSalary() + " EGP";
    }
}

class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary,
                                  String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50.0);
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Administrative Employee\n"
                + super.toString()
                + "\nDepartment: " + department
                + "\nWorking Hours: " + workingHours
                + "\nCalculated Salary: " + calculateSalary() + " EGP";
    }
}

public class Main {
    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(
                101, "Ahmed", 10000.0, "Computer Science", 3
        );

        AdministrativeEmployee admin = new AdministrativeEmployee(
                102, "Mona", 7000.0, "Human Resources", 160
        );

        System.out.println("===== Lecturer Information =====");
        lecturer.displayInfo();
        System.out.println("Lecturer Salary: " + lecturer.calculateSalary() + " EGP");
        System.out.println("Lecturer Salary with 500 EGP Bonus: "
                + lecturer.calculateSalary(500.0) + " EGP");

        System.out.println("\n===== Administrative Employee Information =====");
        admin.displayInfo();
        System.out.println("Administrative Employee Salary: "
                + admin.calculateSalary() + " EGP");
        System.out.println("Administrative Employee Salary with 500 EGP Bonus: "
                + admin.calculateSalary(500.0) + " EGP");

        System.out.println("\n===== Printing Objects =====");
        System.out.println(lecturer);
        System.out.println();
        System.out.println(admin);

        System.out.println("\n===== Polymorphism Test =====");
        Employee employeeReference = new Lecturer(
                103, "Omar", 12000.0, "Software Engineering", 2
        );
        System.out.println("Salary through Employee reference: "
                + employeeReference.calculateSalary() + " EGP");
    }
}
