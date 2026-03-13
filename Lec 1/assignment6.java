
import java.util.Scanner;

// input currency in rupees and output in USD


public class assignment6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER AMOUNT IN RUPEES - ");
        double currency = scanner.nextInt();
        double dollar = currency*(0.0111);
        System.out.println("Currency in dollar is- " + "$"+ dollar );
    }
}