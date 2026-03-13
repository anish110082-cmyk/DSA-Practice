
public class mountainarray {

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,3,1};
        int target = 3;
        int ans = search(arr,target);
        System.out.println(ans);
    }
    

  static int search(int [] arr , int target ){
    int peak = PeakInMountainArray(arr);
    int firsttry = OrderAgnosticBS(arr,target , 0 , peak);
    if(firsttry != -1){
        return firsttry;
    }
    return OrderAgnosticBS(arr, target , peak+1 , arr.length -1);
}
 static int PeakInMountainArray(int [] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int mid = start+ (end - start)/2;
            if (arr[mid]>arr[mid+1]) {
                // 
                end = mid;
            }
            else if (arr[mid]<arr[mid+1]) {
                start = mid +1;
                
            }
        }
        return start;

    }
    static int OrderAgnosticBS(int[] arr ,int target , int start , int end){
        // int start = 0;
        // int end = arr.length -1;
        boolean isAsc = arr[start]<arr[end];
        System.out.println(isAsc);
        while(start <= end){
            int mid = start + (end -start)/2;
            if(target == arr[mid]){
                return mid;
            }
            if (isAsc) {
                if(target>arr[mid]){
                    start = mid+1;
                }
                else if(target<arr[mid])
                    end = mid-1;
                
            }
            else{
                if(target>arr[mid]){
                    end = mid-1;
                }
                else if(target<arr[mid]){
                    start = mid+1;
                }
            }
        }
        return -1;

    }

}