//q1
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double radius;
        System.out.print("Enter the radius: ");
        radius = input.nextDouble();

        double area =  Math.pow(radius, 2.0) * Math.PI;
        double circ = radius * 2 * Math.PI;

        System.out.println("Area: "+ String.format("%.2f",area));
        System.out.println("Circ: "+ String.format("%.2f", circ));

    }
}

//q2
import java.util.Scanner;

public class Problem2 {
    public  static void main(String [] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the price: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter how many: ");
        double unitsCount = input.nextInt();

        final double tax = 0.14;
        double subTotal = unitPrice * unitsCount;
        System.out.println("Subtotal: " + String.format("%.2f", subTotal) + " Tax: "+ String.format("%.2f", subTotal * tax) + " Total: " + String.format("%.2f", (subTotal + subTotal * tax)));
    }
}

//q3
import java.util.Scanner;

public class Problem3 {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first score: ");
        int score1 = input.nextInt();
        
        System.out.print("Enter the sec score: ");
        int score2 = input.nextInt();

        System.out.print("Enter the third score: ");
        int score3 = input.nextInt();

        float avg = (float) (((score1 + score2 + score3)) / 3.0);
        System.out.println("Average: " + (int)avg);
        System.out.println("Average: " + String.format("%.2f", avg));
    }
}

//q4
import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter days: ");
        int days = input.nextInt();

        int weeks = days / 7;
        days -= weeks * 7;

        System.out.println("Weeks: " + weeks + " Days: " + days);
    }    
}
