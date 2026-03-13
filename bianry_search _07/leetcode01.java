// FIND THE SMALLEST NUMBER GREATER THAN THE TARGET
// LETTERS = [C,F,J,=]
public class leetcode01 {
    public static void main(String[] args) {
        char[] arr = {'c','f','j'};
        char target = 'f';
        char ans = smallestnumber(arr,target);
        System.out.println(ans);
    }
    static char smallestnumber(char [] arr , char target){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = end + (start-end)/2;
            if(target<arr[mid]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return arr[start%arr.length];
        

    }
    
}
