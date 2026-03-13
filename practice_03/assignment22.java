package practice_03;
// SUBTRACT THE PRODUCT AND SUM OF DIGITS OF AN INTEGER

import java.util.Scanner;


public class assignment22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        System.out.print("ENTER AN INTEGER :");
        int n = scanner.nextInt();
       
        int sum = 0;
        int product =1;
        int temp =n;
        while(temp>0){
            int digit = temp%10;
            System.out.println(digit);
            sum = sum + digit;
            product = product*digit;
            temp = temp/10;
             
          
        }
        // System.out.println(sum);
        
        // System.out.println(product);
        // // System.out.println(digit);
        // System.out.println(temp);

       int difference = product - sum;
       System.out.println(" THE DIFFERENCE BTW PRODUCT AND SUM IS " + difference);

    }
    
}
