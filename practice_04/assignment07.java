package practice_04;

import java.util.Scanner;

public class assignment07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER A NUMBER - ");
        int n = scanner.nextInt();
        prime(n);
    }
    static boolean prime(int n){
        if(n<=1){
            return false;
        }
        for(int i =2 ;i <n ; i++){
            if(i%2 == 0){
                return false;
            }
        }
        
    }
   
    
    
}
