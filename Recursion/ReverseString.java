package Recursion;
import java.util.Scanner;
public class ReverseString {

    static String Reverse(String str,int idx){
        // halting case || base case
        if(idx == str.length()){
            return "";
        }
         
        String ans = Reverse(str, idx+1);
        return ans + str.charAt(idx);
        // return Reverse(str, idx+1) + str.charAt(idx);

    }
    static String Reverse2(String str){
        // halting case || base case
        if(str.length() == 0){
            return "";
        }
         
        String ans = Reverse2(str.substring(1));
        return ans + str.charAt(0);
        // return Reverse(str, idx+1) + str.charAt(idx);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String str = sc.nextLine();
        System.out.println(Reverse(str,0));
        System.out.println(Reverse2(str));

        sc.close();

    }
    
}
