
import java.util.Scanner;

public class Multiplication {
    // public static void main(String[] args) {
    // main();  
    // }
    // static void main() {
    //   Scanner scanner = new Scanner(System.in);
    //   System.out.print("enter first number - " );
    //   int a = scanner.nextInt();
    //   System.out.print("enter second number - "); 
    //   int b = scanner.nextInt();
       
    //   int product = a*b;
    //   System.out.println("The product is " + product);
    // }
    public static void main(String[] args) {
        int ans  = multiply(2,5,10,50);
        System.out.println(ans);
    }
    static int multiply ( int a ,int b ,int c,int d){
      int product = a*b*c*d;
      return product;

    }


  }
// THERE IS NO PASS BY REFERENCE IN JAVA, IT ONLY HAS PASS BY VALUE.
