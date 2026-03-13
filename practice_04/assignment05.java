package practice_04;

import java.util.Scanner;

public class assignment05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER FIRST NO- ");
        int a = scanner.nextInt();
        System.out.print("ENTER SECOND NUMBER- ");
        int b = scanner.nextInt();
        product(a,b);
    }
    static void product(int a , int b){
        // int product = 1;
        int product = a*b;
        System.out.println("THE PRODUCT OF TWO NUMBER IS - " + product);

    }
    
}
