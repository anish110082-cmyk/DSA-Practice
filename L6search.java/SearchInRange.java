
import java.util.Scanner;

public class SearchInRange {
    public static void main(String[] args) {
        int[] nums = {15,21,3,4,46,34,10};
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER THE NO TO SEARCH -");
        int target = scanner.nextInt();
        int ans = linearSearch(nums,target,0,4);
        System.out.println(ans);
        scanner.close();
    }
    static int  linearSearch(int[] arr  , int target , int start ,int end){
        if(arr.length == 0){
            return -1;
        }

        for(int index = start ; index<= end ; index++){
            int element = arr[index];
            if ( element == target){
                return index;
            }
        }
        return -1;
        

    }
    
}
