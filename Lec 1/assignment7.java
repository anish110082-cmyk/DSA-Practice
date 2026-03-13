// To calculate Fibonacci Series up to n numbers

import java.util.Scanner;

public class assignment7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the terms upto (n) :");
        int n = scanner.nextInt();
        int a =0;
        int b = 1;
        System.out.print("Fibonacci Series up to " + n + " terms: ");
        
        for (int i =1; i<=n;i++) {
            System.out.println(a +" ");
            int next = a+b;
            a=b;
            b = next;
            
        }

    }
    
}
