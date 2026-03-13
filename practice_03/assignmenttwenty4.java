package practice_03;
// Sum Of A Digits Of Number

import java.util.Scanner;


public class assignmenttwenty4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER A NUMBER : ");
        int n = scanner.nextInt();
        int sum = 0;
        while(n>0){
            int digit = n%10;
            sum = sum+digit;
            n =n/10;
        }
        System.out.println(" the sum is - " + sum);
        
    }
    
}
