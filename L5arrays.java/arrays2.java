import java.util.Arrays;
import java.util.ArrayList;


public class arrays2 {
    // PRIMITIVES - ARE STORED IN STACK MEMORY
    // STRING TYPE,ARRAY TYPE ,ETC - ARE STORED IN HEAP MEMORY
    // 2D ARRAYS [][]
    // ARRAY LIST - UNLIKE NORMAL ARRAYS(FIXED SIZE), AN ARRAY LIST CAN BE GROWN OR SHRINK, ELEMENTS CAN BE INSERTED OR REMOVED AT ANY POISTION
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(67);
        list.add(45);
        list.add(18);
        list.add(34);
        list.add(10);
        System.out.println(list.contains(25));
        System.out.println(list);
        list.set(0,07);
        System.out.println(list);
        list.add(5, 455);
        System.out.println(list);
        
    }
}
