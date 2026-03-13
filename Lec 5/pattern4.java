public class pattern4 {
    public static void main(String[] args) {
        pattern(5);
    }
    static void pattern(int n){
        for(int row = 1; row<= 5; row++ ){
            for(int col =1 ; col<= row ; col++){
                System.out.print(col + " ");
            }
            System.err.println("  ");
        }
    }
    
}
