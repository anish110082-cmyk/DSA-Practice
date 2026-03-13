package practiceee;

public class pattern12 {
    public static void main(String[] args) {
        int n = 5;
        
        for(int row = 1 ;  row<= n; row++){
            for(int col =1 ; col <= row; col++){
                int sum = row+ col;
                if (sum%2 == 0) {
                    System.out.print("1" + " ");
                    
                }
                else{
                    System.out.print("0" + " ") ;
                }
                    
                }
                System.out.println();
            }
            // System.out.println();
        }
    }
    

