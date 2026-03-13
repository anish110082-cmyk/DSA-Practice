package practice_04;

import java.util.Scanner;

public class assignment04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" ENTER FIRST NUMBER: ");
        int a = scanner.nextInt();
        System.out.print(" ENTER SECOND NUMBER: ");
        int b = scanner.nextInt();
        Sum(a,b);
        
        
    }
    static void Sum(int num1 ,int num2){
        int sum = 0;
        sum = num1 + num2;
        System.out.println( "sum of two numbers is " + sum);
    }
    
    
}
