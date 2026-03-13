package practice_04;

import java.util.Scanner;

public class assignment06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER RADIUS OF CIRCLE - ");
        double r = scanner.nextDouble();
       
        circumference(r);
        area(r);
    }
    static void circumference(double r){
        double c = 2*3.14*r;
        System.out.println("THE CIRCUMFERENCE OF THE CIRCLE IS " + c);
    }
    static void area(double r){
        double a = 3.14*r*r;
        System.out.print("THE AREA OF CIRCLE IS " + a);
    }
    
}
