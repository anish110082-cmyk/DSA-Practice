package practice_04;

import java.util.Scanner;

public class assignment11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHOOSE FACTORIAL IS TO BE FOUNDED : ");
        int num = scanner.nextInt();
        int ans = factorial(num);
        System.out.println(ans);

        
    }
    static int factorial(int num){
        int fact =1;
        for(int i =1 ; i<= num; i++){
        fact = fact*i;
        }

        // System.out.println(fact);
        return fact;

        

     }

}

