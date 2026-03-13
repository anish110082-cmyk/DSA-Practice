package practice_04;
// Write a function to check if a given triplet is a Pythagorean triplet or not. (

import java.util.Scanner;


public class assignment10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER FIRST NUMBER : ");
        int num1 = scanner.nextInt();
        System.out.print("ENTER SECOND NUMBER : ");
        int num2 = scanner.nextInt();
        System.out.print("ENTER THIRD NUMBER : ");
        int num3 = scanner.nextInt();
        triplet(num1,num2,num3);
    }
    static void triplet(int a , int b ,int c){
        if (a*a == b*b+c*c || b*b == c*c+ a*a || c*c == a*a+b*b) {
            System.out.println("THE NUMBER " + a +","+ b +","+ c +" IS A PYTHAGORUS TRIPLET");
            
        }
        else{
            System.out.println("THE NUMBER " + a +","+ b +","+ c +" IS NOT A PYTHAGORUS TRIPLET");
        }
    }
    
}
