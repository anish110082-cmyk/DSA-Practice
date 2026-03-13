
//  ARRAYS - COMBINATION OF DATA TYPES OF SAME KIND
// SYNTAX - DATATYPE[]VARIABLE_NAME=NEWDATATPE(SIZE);

// import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class arrays {
    // STORING 5 ROLL NO
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] rnos = new int[5];

        for(int i = 0; i< rnos.length; i++){
        System.out.print(" Enter roll no - ");
//         rnos[i] = scanner.nextInt(); This line fills your array with user input values, one by one.

// Without this line, your array would always remain [0,0,0,0,0]

        }
        System.out.println("the roll codes are -" + Arrays.toString(rnos));
        scanner.close();

    }
    
}
