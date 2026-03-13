import java.util.Scanner;

// Take 2 numbers as input and print the largest number

public class assignment4 {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.println("YOU SHOULD GIVE TWO NUMBERS AS INPUT");
      System.out.print("ENTER FIRST NUMBER - ");
      int firstno = scanner.nextInt();
      System.out.print("ENTER SECOND NUMBER- ");
      int secondno = scanner.nextInt();
      if (firstno>secondno) {
        System.out.println("FIRST NUMBER " + firstno + " IS LARGER WHEN COMPARED TO SECOND NUMBER");
      }
      else {
        System.out.println("SECOND NUMBER " + secondno + " IS GREATER WHEN COMPARED TO FIRST NUMBER");
      }
      
        
    }
    
}
