package Lec4;

// SHADOWING - WHEN A VARIABLE IN LOWER SCOPE HAS THE SAME NAME AS A VARIABLE IN UPPER SCOPE , THEN THE LOWER VARIABLES HIDES/SHADOWS THE OUTER VARIABLE INSIDE THAT BLOCK

public class Shadowing {
    static int x =90;
    public static void main(String[] args) {
        // System.out.println(x);      90
        int x =40;
        // System.out.println(x);      40
        fun();
    }
    static void fun(){
        // System.out.println(x);      90
    }
}
