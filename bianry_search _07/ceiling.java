public class ceiling {
    // SMALLEST NUMBER IN ARRAY GREATER OR EQUAL TO TARGET
    public static void main(String[] args) {
        int [] array = {2,4,6,8,10,14,16,18};
        int target = 17;
        int ans = ceeiling(array,target);
        System.out.println(ans);
    }
    static int ceeiling (int [] array ,int target){
        int start = 0;
        int end = array.length-1;
        while(start<=end){
            int mid = start+(end -  start)/2;
            if(target>array[mid]){
                start = mid+1;
            }
            else if(target<array[mid]){
                end = mid-1;
            }
            else {
                return mid;
            }

        }
        return array[start];
    }
    
}
