// q1
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] arguments) {
        Scanner reader = new Scanner(System.in);
        double val = getDouble(reader, "Enter a number: ");
        System.out.println("Number Entered: " + val);

        System.out.print("Enter temperature in Celsius: ");
        double tempC = reader.nextDouble();
        System.out.println(celsiusToFahrenheit(tempC) + " F");
    }

    public static double getDouble(Scanner sc, String msg) {
        System.out.print(msg);
        double res = sc.nextDouble();
        return res;
    }

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0 + 32);
    }
}

// q2
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] arguments) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter Diameter: ");
        double diamInput = keyboard.nextDouble();
        System.out.print("Enter Height: ");
        double heightInput = keyboard.nextDouble();

        System.out.println("Volume: " + Math.round(coneVolume(diamInput, heightInput) * 10.0) / 10.0);
    }    
    
    public static double coneVolume(double diameter, double height) {
        double radius = diameter * 0.5;
        double calculatedVol = (1.0/3.0) * Math.PI * radius * radius * height;

        return calculatedVol;
    }
}

//q3
public class Problem3 {
    public static void main(String[] params) {
        System.out.println(avg(4, 7));
        System.out.println(avg(2, 4, 9));
        System.out.println(avg(2.5, 3.5));
    }   
    
    public static double avg(int num1, int num2) {
        return (double) ((num1 + num2) / 2.0);
    }
    
    public static double avg(int val1, int val2, int val3) {
        return (double) ((val1 + val2 + val3) / 3.0);
    }
    
    public static double avg(double d1, double d2) {
        return ((d1 + d2) / 2.0);
    }
}

//q4
import java.util.Scanner;

public class Problem4 {
    public static void main(String[] argsList) {
        Scanner scanObj = new Scanner(System.in);
        System.out.print("Enter an email: ");
        System.out.println(maskEmail(scanObj.next()));
    }    
    
    public static String maskEmail(String addressInput) {
        addressInput = addressInput.trim();

        int atSymbolLoc = addressInput.indexOf("@");
        if(atSymbolLoc == -1)
            return "Not Valid";

        char[] addressChars = addressInput.toCharArray();
        for(int m = 2; m < atSymbolLoc; m++)
            addressChars[m] = '*';
        
        for(int n = atSymbolLoc + 1; n < addressChars.length; n++)
            addressChars[n] = Character.toLowerCase(addressChars[n]);
            
        addressInput = new String(addressChars);

        return addressInput;
    }
}
