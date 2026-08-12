package String;

public class String_Palindrom {

    static boolean Palindrome(String str){
        int left = 0;
        int right = str.length()-1;
        str = str.toLowerCase();
        while(left <= right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        String str = "ShuBham";
        System.out.println(Palindrome(str));
    }
}
