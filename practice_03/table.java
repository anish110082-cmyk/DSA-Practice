package practice_03;

import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHOOSE TABLE IS TO BE PRINTED: ");
        int num = scanner.nextInt();
        int mul = 1;
        
        for(int i =1 ; i <= 10 ; i++){
            mul = num*i;
            System.out.println(num + " *" + i + "=" + mul);
        }


    }
    
}
