package String;
// import java.util.*;
public class Palindrome {
    public static void main(String[] args) {

        // Method 1  With the help of StringBuilder
        // String str = "abcba";
        // StringBuilder gtr = new StringBuilder(str);
        // gtr.reverse();
        // String ctr = gtr + "";
        // if(str.equals(ctr)) System.out.println("Palindrome");
        // else 
        //     System.out.println("No palindrome");

        // Method 2  WIthout StringBuilder
        String str = "abcba";
        int i=0,j=str.length()-1;
        boolean flag = true;
        while(i < j){
            if(str.charAt(i) != str.charAt(j)){
                flag = false;
                break;
            }
            i++;
            j--;
        }
        if(flag == true){
            System.out.println("Palindrom.");
        }
        else{
            System.out.println("No palindrom");
        }

    }
    
}
