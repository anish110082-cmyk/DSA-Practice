package practice_04;

import java.util.Scanner;

public class assignment08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("INPUT THE STUDENT'S MARKS : ");
        int m = scanner.nextInt();
        grade(m);
    }
    static void grade(int a){
        // a = Scanner.nextInt();
        
        if (a>=91 && a<=100) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS AA ");
            
        }
        else if (a>=81 && a<= 90) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS AB ");
            
        }
        else if (a>=71 && a<= 80) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS BB ");
        }
        else if (a>=61 && a<= 70) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS BC ");
        }
        else if (a>=51 && a<= 60) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS CD ");
        }
        else if (a>=41 && a<=50 ){
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS DD ");

        }
        else if (a<=40) {
            System.out.println("THE MARKS ARE " +a+ " AND THE GRADE IS FAIL ");
            
        }
    }
}
