package practiceee;

public class butterfly {
    public static void main(String[] args) {
        int n = 6;
        // 1st part
        for(int i = 1 ; i<=n ; i++){
            for(int j =1 ; j<=i ; j++){
                System.out.print("*");
            }
        
        // spaces
        int spaces = 2*(n-i);
        for(int j = 1; j<=spaces ; j++){
            System.out.print(" ");

        }
        // 2nd part
        for(int j = 1 ; j<=i ; j++){
            System.out.print("*");
        }
        System.out.println("");
       
    }
    // 2nd syntax reverse of the above pattern
    // 1st part
        for(int i = n ; i>= 1; i--){
           for(int j = 1; j<= i; j++){
            System.out.print("$");
        }
        // SPACES
          int spaces = 2*(n-i);
          for(int j = 1; j<= spaces;j++){
            System.out.print(" ");
        }
        // 2nd part
          for(int j =1 ;j<=i;j++){
            System.out.print("$");
        }
          System.out.println();
        }
    
    
    }
    
}
