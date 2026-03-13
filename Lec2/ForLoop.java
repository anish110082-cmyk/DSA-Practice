package Lec2;

import java.util.Scanner;

public class ForLoop {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.print("ENTER A NUMBER- ");
      int num = scanner.nextInt();
      int a = 0;
      int b = 1;
      for(int a = num ; a<= 8; a++ ) {
        System.out.println(a);
        
      }
      scanner.close();
  }
}

