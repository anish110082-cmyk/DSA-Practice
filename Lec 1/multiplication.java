
import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int firstnumber = input.nextInt();
        int secondnumber = input.nextInt();
        int multiplication = firstnumber*secondnumber;
        System.out.println("the multiplication result is - " + multiplication);
        input.close();

    }
    
}
