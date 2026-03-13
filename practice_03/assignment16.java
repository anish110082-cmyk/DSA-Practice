package practice_03;
// HCF OF TWO NUMBERS

import java.util.Scanner;

public class assignment16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" ENTER FIRST NUMBER - ");
        int a =scanner.nextInt();
        System.out.print(" ENETR SECOND NO - ");
        int b = scanner.nextInt();
        int hcf =1;

        for(int i =1 ; i <= Math.min(a, b); i++){
            if (a % i ==0 && b%i == 0) { 
                 hcf = i;
            }
            
           
        }
        int lcm = (a*b)/hcf;
        System.out.println(" the hcf of the two numbers is - " + hcf);
        System.out.println(" the lcm of the two numbers is - " + lcm);


        
    }
    
}
