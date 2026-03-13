
import java.util.Scanner;

public class inputs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        String dob = input.nextLine();
        System.out.println("Your Name Is - " + name);
        System.out.println("YOUR DATE OF BIRTH IS - " + dob);
        input.close();
    }
    
}
