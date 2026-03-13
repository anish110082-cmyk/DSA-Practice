package practice_04;
// Write a program to print the factorial of a number by defining a method named 'Factorial'. 

import java.util.Scanner;


public class assignment09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHOOSE FACTORIAL IS TO BE FOUND : ");
        int num = scanner.nextInt();
        factorial(num);
    }
    static void factorial(int n){
        int fact =1;
        for(int i =1 ; i <=n ;i++){
           fact = fact*i;

        }
        System.out.println(fact);
    }
    
}
