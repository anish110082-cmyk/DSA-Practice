package practice_04;

import java.util.Scanner;

public class assignment12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER A WHOOSE HCF IS TO BE FOUND - ");
        int a = scanner.nextInt();
        System.out.print("ENTER THE NUMBER B WHOOSE HCF IS TO BE FOUND - ");
        int b = scanner.nextInt();
        int ans = hcf(a,b);
        System.out.println("THE HCF IS FOUND TO BE " + ans);
        int lcm = (a*b)/ans;
        System.out.println("THE LCM IS FOUND TO BE " + lcm);

        
        
    }
    static int hcf(int a , int b){
        int hcf = 1;
        for( int i =1 ; i<= Math.min(a,b) ; i++){
            if(a % i == 0 && b % i == 0){
                hcf = i;
            }
            // System.out.println(hcf);
            
        }
        return hcf;

    }
    
}
