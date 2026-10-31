//q1
import java.util.Scanner;

public class Problem1 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a score: ");

        float score = input.nextFloat();
        char grade = score >= 90 ? 'A' : score >= 80 ? 'B' : score >= 70 ? 'C' : score >= 60 ? 'D' : 'F';

        System.out.println("Grade: " + grade);
    }
}

//q2
import java.util.Scanner;

public class Problem2 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");

        int year = input.nextInt();
        if (((year % 4 == 0) && (year % 100 != 0)) || year % 400 == 0)
            System.out.println("Leap Year");
        else
            System.out.println("Not a leap year");
    }
}

//q3
import java.util.Scanner;

public class Problem3 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first num: ");
        float firstN = input.nextFloat();
        System.out.print("Enter the operator: ");
        char op = input.next().charAt(0);
        System.out.print("Enter the first num: ");
        float secN = input.nextFloat();

        float output;

        switch(op)
        {
            case '+':
                output = firstN+secN;
                break;
            case '-':
                output = firstN - secN;
                break;
            case '*':
                output = firstN * secN;
                break;
            case '/':
                output = firstN / secN;
                break;
            
            default:
                output = -1;
        }

        System.out.println("Result: " + output);
    }
}

//q4
import java.util.Scanner;

public class Problem4 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the three sides:");
        float a = input.nextFloat();
        float b = input.nextFloat();
        float c = input.nextFloat();
        
        String output;

        if (a + b < c || a + c < b || b + c < a)
            output = "Not a valid triangle";
        else if (a == b && b == c)
            output = "Equilateral";
        else if (a==b || a==c || b==c)
            output = "Isosceles";
        else
            output = "Scalene";

        System.out.println(output);
    }
}
