package practice_03;
// Take integer inputs till the user enters 0 and print the largest number from all

import java.util.Scanner;

public class assignment25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("TAKE INTEGER INPUTS - ");
        int n = scanner.nextInt();
        int max = Integer.MIN_VALUE;
        while(n!=0){
            n = scanner.nextInt();
            if (n > max) {
                max = n;
                
            }

        }
        System.out.println(" the max no is - " + max);
    }
    
}
