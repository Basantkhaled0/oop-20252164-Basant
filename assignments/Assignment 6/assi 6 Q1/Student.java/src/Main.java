
class Student {

    private String studentID;
    private String studentName;
    private double GPA;


    public Student(String studentID, String studentName, double GPA) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.GPA = GPA;
    }


    public Student() {
        studentID = "000";
        studentName = "Unknown";
        GPA = 0.0;
    }


    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }


    public String getStudentID() {
        return studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getGPA() {
        return GPA;
    }


    public boolean isHonorStudent() {
        return GPA >= 3.5;
    }
}


public class Main {

    public static void main(String[] args) {


        Student student1 = new Student("123", "Ali", 3.2);


        Student student2 = new Student();


        student2.setGPA(3.8);


        System.out.println("Student 1:");
        System.out.println("ID: " + student1.getStudentID());
        System.out.println("Name: " + student1.getStudentName());
        System.out.println("GPA: " + student1.getGPA());
        System.out.println("Honor Student: " + student1.isHonorStudent());

        System.out.println();


        System.out.println("Student 2:");
        System.out.println("ID: " + student2.getStudentID());
        System.out.println("Name: " + student2.getStudentName());
        System.out.println("GPA: " + student2.getGPA());
        System.out.println("Honor Student: " + student2.isHonorStudent());
    }
}
