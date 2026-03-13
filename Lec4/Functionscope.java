package Lec4;

public class Functionscope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int marks = 50;
        System.out.println(marks);
    }
    static void random(int num) {
        // int num = 67;
        System.out.println(num);
        // System.out.println(marks);
    }
    
}
