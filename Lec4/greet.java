
import java.util.Scanner;

public class greet {
    public static void main(String[] args) {
    String message = greeting();
    System.out.println(message);   
        
    }
    static String greeting(){
        Scanner scanner = new Scanner(System.in);
        String greet = scanner.next();
        return greet;

    }
    
}
