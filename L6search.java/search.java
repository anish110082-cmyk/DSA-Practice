public class search{
    // Linear search (also called sequential search) is a simple searching technique in Java where we check each element one by one in a list or array until the required element is found or the list ends.
    public static void main(String[] args) {
        int[] nums = { 23, 45,18,34,10,78,35};
        int target = 154;
        int ans = linearSearch(nums,target);
        System.out.println(ans);
    }
    // This method belongs to the class, does not need an object, takes an array and a target value, and returns an integer result.
    static int linearSearch(int []arr, int target){
        if(arr.length == 0){
            return -1;
        }
        // If you don’t use a for loop (or any loop), only ONE element will be checked.
        // So linear search will not work for the whole array.
        for(int index = 0; index< arr.length ; index++){
            int element = arr[index];
            if(element == target){
                return index;
            }
        }
        return -1;

    }

}