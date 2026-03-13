
import java.util.Scanner;

public class sum {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int firstno = input.nextInt();
        int secondno = input.nextInt();
        int sum = firstno + secondno;
        System.out.println("the sum is - " + sum);
        input.close();

    }
}
