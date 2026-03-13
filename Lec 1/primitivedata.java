
import java.util.Scanner;

public class primitivedata {
//   public static void main(String[] args) {
//       Scanner input = new Scanner(System.in);
//       System.out.print("please enter some input:");
//       int rollno = input.nextInt();
//       System.out.println("your roll no is "+ rollno);
//       input.close();
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.println("Start entering your inputs");
        int rollcode = input.nextInt();
        // char letter = input.next();
        float marks = input.nextFloat();
        double largedecimalnumbers = input.nextDouble();
        // long Biginteger = input.nextBigInteger();
        boolean check = true;
        System.out.println("your rollcode is -" + rollcode);
        System.out.println("your marks is -" + marks);
        System.out.println("your large decimal number is -" + largedecimalnumbers);
       
        System.out.println("your boolean ans is -" + check);
        input.close();


          
      }

  }
    

// PRIMITIVE DATA TYPE - Any data type that cannot be further broken into another data type is called primitive data type.

