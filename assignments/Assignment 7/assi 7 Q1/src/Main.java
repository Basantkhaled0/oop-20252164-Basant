
import java.util.Scanner;

class Rectangle {


    private double length;
    private double width;


    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }


    public Rectangle() {
        length = 0;
        width = 0;
    }


    public double calculateArea() {
        return length * width;
    }


    public boolean isSquare() {
        return length == width;
    }


    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}




public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);



        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();



        Rectangle rect = new Rectangle(length, width);


        
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());

        System.out.println("Area: " + rect.calculateArea());

        System.out.println("Is Square: " + rect.isSquare());

    }
}
