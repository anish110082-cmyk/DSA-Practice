
import java.util.Scanner;

// Write a program to print whether a number is even or odd, also take input from the user

public class assignment1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ENTER A NUMBER - ");
        int num = scanner.nextInt();
        if (num%2 == 0) {
            System.out.println(num+ "number is even");
            
        }
        else{
            System.out.println("Number is odd");
        }
        
        
    }
    
}
