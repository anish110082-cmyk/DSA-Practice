package Lec4;   

import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        total();
    }

    static void total() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("ENTER NUMBER 1 - ");
        int num1 = scanner.nextInt();

        System.out.println("ENTER NUMBER 2 - ");
        int num2 = scanner.nextInt();

        int total = num1 + num2;
        System.out.println("the sum is " + total);

        scanner.close();
    }
}
