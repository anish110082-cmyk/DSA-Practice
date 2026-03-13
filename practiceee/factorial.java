package practiceee;
import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);  
     System.out.println("ENTER A NUMBER OF WHICH FACTORIAL IS TO BE CALCULATED");  
     int n = scanner.nextInt();
     int fact = 1;
    //  for(int i =1;i <= n; i++){  .i is defined inside for loop because it is only used inside that loop to count and control how many times loop should run.
        fact = fact*i;

     }
     System.out.println("factorial is "+ fact);
     
    }
      

}
