package Lec4;
// VARIABLE ARGUMENTS - 
// WHEN WE DON'T  KNOW HOW MANY ARGUMENTS A FUNCTION/METHOD WILL RECEIVE SO WE ALLOW UNLIMITED PARAMETERS
// IN JAVA THIS IS DONE BY USING VARIABLE ARGUMENTS(...operator)

import java.util.Arrays;

public class Varargs {
    public static void main(String[] args) {
        multiple(2,3, "anish","pathak", "java","code","learning");
        fun(12,25,45,60);
        
    }
    
        static void multiple(int a, int b ,String...v) {
            System.out.println(Arrays.toString(v));

        }
    
    
        static void fun(int...v) {
            System.out.println(Arrays.toString(v));
        }
    
}
