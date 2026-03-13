package practiceee;

public class pattern8 {
    public static void main(String[] args) {
        int n = 4;
        for(int row =1 ; row <= n ; row++){
            // inner loop space print
            for(int col =1 ; col <= n - row ; col++ ){
                System.out.print(" ");
            }
            // inner loop star print
            for(int col =1 ; col<= row ; col++ ){
                System.out.print("*");
            }
        
          System.out.println();
        }

    }
     
    
}
