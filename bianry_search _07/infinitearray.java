public class infinitearray {
    public static void main(String[] args) {
        int [] arr = {10,13,16,18,19,39,48,99,129,234,446,456};
        int target = 19;
        System.out.println(ans(arr,target));
        
    }
    static int ans(int [] arr , int target){
        // FIRST FIND THE RANGE
        // FIRST START WITH A BOX OF SIZE 2
        int start = 0;
        int end =1;
        // CONDITION FOR TARGET TO LIE IN THE RANGE

        while(target>arr[end]){
            // this is my new start
            int temp = end+1;

            // DOUBLE THE BOX VALUE
            // END = PREVIOUS END +(SIZE OF BOX)*2

            end = end+(end - start +1)*2;
            start = temp;
        }
        return binarysearch(arr,target,start,end);
    }
    static int binarysearch(int [] arr , int target ,int start , int end){
        while(start<=end){
            int mid = start+(end - start)/2;
            if(target>arr[mid]){
                start = mid+1;
            }
            else if (target<arr[mid]) {
                end = mid -1;                
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    
}
