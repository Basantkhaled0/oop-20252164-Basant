class Student {
    private int studentId;
    private String studentName;
    private static int studentCount = 0;
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount++;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }


    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo() {
        System.out.println("ID: " + studentId +
                ", Name: " + studentName);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Ali");
        Student s2 = new Student(102, "Mona");
        Student s3 = new Student(103, "Omar");
        Student s4 = new Student(104, "Sara");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total students: " +
                Student.getStudentCount());
    }
}