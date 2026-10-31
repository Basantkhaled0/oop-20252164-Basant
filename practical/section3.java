//q1
import java.util.Scanner;

public class LargestNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int newNum = 0;
        while(newNum >= 0)
        {
            System.out.print("Enter a number: ");
            newNum = input.nextInt();
            n = Math.max(newNum, n);
        }
        
        System.out.println("Largest num = "+ n);
    input.close();
}    
}

//q2
import java.util.Scanner;

public class PrimeNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        for(int i = 2; i < n; i++)
        {
            if(n%i == 0)
            {
                System.out.println("Not Prime");
                return;
            }
        }
        System.out.println("Prime");
        input.close();
}  
}   

//q3
import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        
        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print(j);
            }
            System.out.println("");
        }
    
        input.close();
    }    
}

//q4
import java.util.Scanner;

public class RevNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int newNum = 0;
        while (n > 0)
        {
            newNum *= 10;
            int dig = n % 10;
            newNum +=dig;
            n /= 10;
        }
        
        System.out.println(newNum);
        input.close();
}    
}
