//q1
import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= 12; j++)
            {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }    
}
//q2
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int sum = 0;

        while (n > 0) {
            int dig = n%10;
            sum+= dig;

            n /= 10;
        }

        System.out.println("Sum: " + sum);
    }    
}

//q3
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
//q4
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scan.nextInt();
        int max = n;
        int min = n; 
        double sum = n;
        double counter = 1.0;
        while(n > 0) {
            System.out.print("Enter a number: ");
            n = scan.nextInt();
            if (n == 0)
                break;
            max = max > n ? max : n;
            min = min < n ? min : n;
            sum += n;
            counter++;
        } 

        System.out.println("Min: " + min + " Max: " + max + " Sum: " + sum + " Avg: " + sum / counter);

    }
}
//q5
import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= i; k++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
//q6
import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int sum = 0;
        for(int i = 1; i < n; i++)
        {
            if(n % i == 0)
                sum += i;
        }

        if(sum == n)
            System.out.println("Perfect");
        else
            System.out.println("Not perfect");
        
    }
}
