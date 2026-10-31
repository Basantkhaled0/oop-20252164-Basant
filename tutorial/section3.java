//q1
public abstract class Problem1 {
        public static void main(String[] args) {
            int evenSum = 0;
            for(int i = 2; i <= 100; i+=2)
            {
                evenSum += i;
            }

            System.out.println("Sum: " + evenSum);
        }
}

//q2
public class Problem2 {
    public static void main(String[] args) {
        for(int i = 1; i <= 5; i++)
        {
            for (int j = 1; j <= 12; j++)
            {
                System.out.print(i * j + "  ");
            }
            System.out.println();
        }
    }    
}
