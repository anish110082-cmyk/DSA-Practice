public class bsearch03 {
    public static void main(String[] args) {
        int [] arr = {2,4,6 ,8,18,34,45,99,1234,12345};
        int target = 45;
        int ans = binarysearch(arr,target);
        System.out.println("the index of the element is " + ans);
    }
    static int binarysearch(int [] arr ,int target){
        int start = 0;
        int end = arr.length -1;
        while(start<=end){
            int mid = start + (end -start)/2;
            if (target < arr[mid]){
                end = mid-1;
            }
            else if(target>arr[mid]){
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;

    }

}
