import java.util.Arrays;

public class Searchin2dArrays {
    public static void main(String[] args) {
        int [][] arr = {
            {23,4,1},
            {18,12,3,9},
            {78,99,34,56},
            {18,12}
        
        };
        int target = 23;
        int [] ans = search(arr,target);
        // In Java, arrays do NOT print their contents by default.
        // array.tostring converts the array into a human-readable string.
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
    }
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE;
        for (int[] arr1 : arr) {
            for (int col = 0; col < arr1.length; col++) {
                if (arr1[col] > max) {
                    max = arr1[col];
                }
            }
        }
        return max;
    }
    static int[] search(int[][] arr, int target){
        for(int row = 0; row < arr.length ; row++){
            for(int col = 0 ; col< arr[row].length ; col++){
                if(arr[row][col] == target){
                    // Returns position as an array
                    return new int[]{row,col};
                }
            }
    
        }
        return new int[]{-1,-1};
    }
    
}
