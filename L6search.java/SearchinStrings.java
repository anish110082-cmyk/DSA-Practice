

public class SearchinStrings {
    public static void main(String[] args) {
        String name = "ANISH";
        // Scanner scanner = new Scanner(System.in);
        char target  = 'K';
        // int ans = (search(name,target));
        System.out.println(search(name, target));
        

    }
    static boolean search(String str , char target){
        // It checks whether the string is empty.
        if(str.length() == 0){
            return false;
        }
        for(int i = 0; i<str.length(); i++ ){
            // It returns the character at index 0, i.e. the first character of the string.
            if(target == str.charAt(i)){
                return true;
            }

        }
        
            return false;
        

    }
    
}

