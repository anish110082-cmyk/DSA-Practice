package practice_03;
// The Fibonacci series is a sequence of numbers where each number is the sum of the two previous numbers

import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHOOSE FIBONACCI SERIES IS TO BE PRINTED:");
        int n = scanner.nextInt();
        
       
        
        int a = 0;
        int b = 1;
        System.out.println("FIBONACCI SERIES UPTO N TERM IS " + n);
        for (int i =1 ; i <= n ; i++){
        System.out.println(a+" ");
        int next = a+b;
        a =b;
        b = next;

    }
    // System.out.println("");
    
    }
    
}
