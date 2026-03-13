package Lec2;

import java.util.Scanner;

public class reoccurence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("ENTER A NUMBER - ");
        int n = input.nextInt();
        
        int count = 0;
        while(n>0){
            int rem = n%10;
            if(rem == 5){
                count++;
            } 
            n = n/10;
        
        }
        input.close();
        //  scanner.close();
        System.out.println("the digit 5 is occuring " + count + " times");

    }
    
    
}
