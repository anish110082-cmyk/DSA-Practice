//  PARAMETERS - they are variables that we can pass in a method so the method can use them while it runs

public class sum {
    public static void main(String[] args) {
        int add = add(99,91);
        System.out.println(add);
        
    }
    static int add(int a , int b){
        int sum = a+ b;
        return sum;
    }
}
