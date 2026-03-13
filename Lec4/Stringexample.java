// RETURNING A VALUE

import java.util.Arrays;

public class Stringexample {
    // public static void main(String[] args) {
    //     String message = greet();
    //     System.out.println(message);

    // }
    // static String greet(){
    //     String greeting = "How are you!";
    //     return greeting;
    // }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        change(arr);
        System.out.println(Arrays.toString(arr));
         
    }
    
        static void change(int[] nums) {
            nums[0] = 99;
        }
    

}

// PARAMETERS - Parameters are variables that we can pass into a method so the method can use it while it runs  