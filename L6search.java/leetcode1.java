//  FIND THE NUMBERS HAVING EVEN NO OF DIGITS AMONG{12,345,2,6,7896}
public class leetcode1 {
    public static void main(String[] args) {
        int [] nums = { 1 ,345,2,6,7896};
        System.out.println(findnumbers(nums));
        System.out.println(checkDigits(nums));
        
    }
    static int findnumbers(int [] nums){
        int count = 0;
        for(int num : nums){
            if(num % 2 == 0){
                count++;
            }

        }
        return count;
    }
    // FUNCTION TO CHECK WHETHER A NO CONTAINS EVEN DIGITS OR NOT.
    // static boolean even(int [] nums){ 
     
    //     for(int num:nums){
    //       int numberofdigits = digits(num);
    //       if (numberofdigits % 2 == 0){
    //         return true;
    //     }
        
    //  }
    //  return false;
    
    //  static int digits(int num){
    //     int count = 0;
    //     while(num>0){
    //         for(int num : nums){
    //             if even(nums){
    //                 count++;
    //             }
    //         }
    //         return count;
    //     }
    //  }
    //  static

    // }
    static int checkDigits(int []nums){
        int count = 0;
        for(int num : nums){
            while(num > 0){
                count++;
                num = num/10;
            }
        }
        return count;


    }
    
}
