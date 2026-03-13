package practiceee;
import java.util.Scanner;
public class table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHOOSE TABLE YOU WANT TO FIND - ");
        int n = scanner.nextInt();
        int mul = 1;
        for(int i =1; i<= 10;i++){
           mul = n*i;
           System.out.println(n + "*" + i + "=" + mul); 
            

        }

    }
    
}
