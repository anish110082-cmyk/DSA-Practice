package practice_03;
// Input a number and print all the factors of that number

import java.util.Scanner;

public class assignment23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("GIVE AN INPUT : ");
        int n = scanner.nextInt();
        for(int i =1 ;i<= n; i++){
            int fact = n%i;
            if (fact == 0) {
                System.out.println(" FACTORS OF " + n + " are : " + i);
                
                
            }
            // else{
            //     System.out.println(" THE NO HAS NO FACTORILAS ");
            // }
        }
    }
    
}
