package Lec4;

public class bscope {
    public static void main(String[] args) {
        int a =10;
        int b= 20;
        System.out.println(a);
    
    {
    // int a = 78; 
    a = 100;
    System.out.println(a);
    int c = 45;
    System.out.println(c);
    }
}
    
    
    
}

// ANY VALUE THAT IS INITIALIZED OUTISDE THE BLOCK , CANNOT BE INITIALIZED INSIDE THE BLOCK
// BUT ANY VALUE INITIALZED INSIDE THE BLOCK CAN ALSO BE INITIALIZED OUTSIDE THE BLOCK
