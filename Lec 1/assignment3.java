
import java.util.Scanner;

// Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest


public class assignment3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the inputs for P,R AND T");
         System.out.print("ENTER P- ");
         int P = scanner.nextInt();
         System.out.print("ENTER R- ");
       
        int R = scanner.nextInt();
        System.out.print("ENTER T- ");
        int T = scanner.nextInt();
        
        int SI = P*R*T/100;
        System.out.println("The Simple Intrest is " + SI);

    }
    
}
