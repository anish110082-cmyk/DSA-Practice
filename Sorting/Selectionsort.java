package Sorting;

public class Selectionsort {


    public static void main(String[] args) {

        int[] arr = {5,4,3,2,1};

        selection(arr);

        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    static void selection(int[] arr){

        for(int i = 0; i < arr.length; i++){

            int last = arr.length - i - 1;
            int maxIndex = getMaxIndex(arr,0,last);

            int temp = arr[maxIndex];
            arr[maxIndex] = arr[last];
            arr[last] = temp;
        }
    }

    static int getMaxIndex(int[] arr,int start,int end){

        int max = start;

        for(int i = start; i <= end; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }

        return max;
    }
}
    

