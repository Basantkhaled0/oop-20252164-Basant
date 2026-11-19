Q1 

package javaapplication6;
import java.util.Scanner;

public class JavaApplication6 {

   
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] nums = new int[6];
        
        System.out.println("Enter 6 numbers : ");
        for(int i = 0 ; i<6 ; i++){
            nums[i] = in.nextInt();
            
        }
        System.out.print("Reverse: ");
        for(int i = 5 ; i>= 0 ; i--){
            System.out.print(nums[i] + " ");
        }
        System.out.println();
        int sum = 0 ; 
        for(int i = 0 ; i<6 ; i++){
            if(nums[i] % 2 == 0){
                sum+=nums[i];
            }
        }
        System.out.println("Sum of even Numbers : " + sum);
        
        int count = 0 ;
        for(int i =0 ; i<6 ; i++){
            if(nums[i] > nums[0]){
                count++;
            }
        }
        System.out.println("Greater than the first number : " + count);
    }
    
}



Q2



package javaapplication7;
import java.util.Scanner;

public class JavaApplication7 {

   
    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        char[][] game = new char[3][3];
        int xC = 0 ;
        int oC = 0 ;
        boolean frow = false;
        System.out.println("Enter 9  cells( X or O ) : ");
        for(int i=0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                game[i][j] = in.next().charAt(0);
            }
        }
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                System.out.print(game[i][j] + " ");
            }
            System.out.println();
        }
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++ ) {
                if(game[i][j] == 'X'){
                    xC++;
                }
                    else if(game[i][j] == 'O'){
                            oC++;
                            }
                }
            }
        System.out.println("X count : " + xC);
        System.out.println("O count : " + oC);
        
        for(int i = 0 ; i<3 ; i++){
            if(game[i][0] == 'X' && game[i][1] == 'X' &&game[i][2] == 'X' ){
                frow = true ; 
            }
        }
        if(frow){
            System.out.println("X has a full row");
        }
        else{
            System.out.println("X Doesnt have a full row");
        }
        
    }
    
}





Q3



package javaapplication8;
import java.util.Scanner;

public class JavaApplication8 {

    
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       char[][] grid = new char[3][4];
       int v= 0 ;
        System.out.println("Enter 3 words (4 letters each ) : ");
        for(int i = 0 ; i<3 ;i++){
            String w= in.next();
            for(int j = 0 ;j<4 ; j++){
                grid[i][j] = w.charAt(j);
            }
        }
        System.out.println();
        for(int i = 0 ; i<3 ;i++){
            for(int j = 0 ;j<4 ; j++){
                System.out.print(grid[i][j] + " ");
                if("aeiou".indexOf(grid[i][j]) != -1){
                    v++;
                }
            }
            System.out.println();
        }
        System.out.print("Columns : ");
        for(int j = 0 ;j<4 ; j++){
            String c = " " ;
             for(int i = 0 ; i<3 ;i++){
                 c+=grid[i][j];
             }
             System.out.print(c + " ");
        }
        System.out.println();
        System.out.println("Vowels: " + v);
        
    }
    
}
