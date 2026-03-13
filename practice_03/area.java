package practice_03;
// Area Of Equilateral Triangle

import java.util.Scanner;


public class area {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE LENGTH OF THE TRIANGLE :");
        int l = scanner.nextInt();
        System.out.print("ENTER THE BREADTH OF THE RECTANGLE : ");
        int b = scanner.nextInt();
        float area = 1/2*l*b;
        System.out.println(area);
        
    }
    
}
