// package BinarySearchIn2DArrays;

public class rowandcolumn {
    public static void main(String[] args) {
        
  
    int [][] arr = {
        {10,20,25,35},
        {16,26,33,37},
        {22,29,39,45},
        {28,37,44,51},
    };
    int target = 49;
    int [] ans = search(arr,target);
    System.out.println(ans[0]+ " " + ans[1]);
    
}
static int[] search (int[][] matrix , int target) {
    int r = 0;
    int c = matrix.length -1;

    while(r<matrix.length && c>0){
        if(matrix [r][c] == target){
            return new int [] {r,c};
        }
        if(matrix [r][c] < target){
            r++;
        }
        else{
            c --;
        }
      

    } 
    return new int [] {-1,-1};
    
  }
}
// Real Movement Example (Searching 49)

// Start:

// 10 20 25 [35]

// 35 < 49 → go DOWN

// 16 26 33 [37]

// 37 < 49 → go DOWN

// 22 29 39 [45]

// 45 < 49 → go DOWN

// 28 37 44 [51]

// 51 > 49 → go LEFT

// 28 37 [44] 51

// 44 < 49 → go DOWN

// Now row = 4 → outside matrix

// So answer:

// -1 -1