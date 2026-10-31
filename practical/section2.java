//q1
import java.util.Scanner;

public class DivisibleNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        if(num % 5 == 0 && num % 3 == 0)
            System.out.println("Divisible by 3 and 5");
        else if (num % 3 == 0)
            System.out.println("Divisible by 3");
        else if (num % 5 == 0)
            System.out.println("Divisible by 5");
        else 
            System.out.println("not divisble by 3 or 5");

        input.close();
    }
    
}
//q2
import java.util.Scanner;

public class Seasons {
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a month: ");
        int month = input.nextInt();
        
        switch (month)
        {
            case 1:
            case 2:
            case 12:
                System.out.println("Winter");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Spring");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Summer");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Fall");
                break;
            default:
                System.out.println("Enter a valid month");
                break;
        }
        input.close();
    }
    
}

