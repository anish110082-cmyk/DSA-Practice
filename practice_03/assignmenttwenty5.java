package practice_03;
// Kunal is allowed to go out with his friends only on the even days of a given month. Write a program to count the number of days he can go out in the month of Augus

import java.util.Scanner;


public class assignmenttwenty5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER NO OF DAYS : ");
        int days = scanner.nextInt();
        int count =0;
        for(int i =1; i<=days;i++){
            if(i%2 == 0){
                count++;
            }
           

        }
        System.out.println("RAHUL CAN GET OUT ON " + count + " DAYS");
        
    }
    
}
