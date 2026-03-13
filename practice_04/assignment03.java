package practice_04;


import java.util.Scanner;

public class assignment03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" ENTER THE AGE OF THE CITIZEN - ");
        int a = scanner.nextInt();
        
        if(a>=18){
            System.out.println("ELIGIBLE TO VOTE ");
        }
        else{
            System.out.println("NOT ELIGIBLE TO VOTE");
        }
        
    }
    
}
