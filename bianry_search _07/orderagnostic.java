//  IT FIRST CHECKS THE ORDER, WHETHER THE GIVEN ARRAY IS SORTED IN ASCENDING OR DESCENDING ORDER AND PERFORMS THE OPERATION AS PER THE SORTING

public class orderagnostic {
    public static void main(String[] args) {
        int[] arr = {456,248,125,121,96,84,75,55,54 };
        int target = 3;
        int ans = OrderAgnosticBinarySearch(arr,target);
        System.out.println(ans);
    }
    static int OrderAgnosticBinarySearch(int[] arr ,int target){
        int start = 0;
        int end = arr.length -1;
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
                if(target<arr[mid]){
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
