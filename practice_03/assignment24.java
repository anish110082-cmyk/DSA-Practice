package practice_03;
// Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop

import java.util.Scanner;


public class assignment24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" give the inputs - ");
//         Why 1st time (before the loop)?

// This is required because:
// The while loop checks the condition first
// Java must know the value of n before it can decide:
// Should the loop run?
// Or should it stop immediately?
        int n = scanner.nextInt();
        int sum = 0;
        while(n>0){
            sum = sum + n;
            // input is taken twice ,One time is needed to START the loop, and the second time is needed to CONTINUE the loop.
            n = scanner.nextInt();
//             Why 2nd time (inside the loop)?
// This is required because:
// The loop must take the next input
// Otherwise, n never changes,That causes an infinite loop
        }
        System.out.print("THE SUM IS -" + sum);
    }
    
}
