package Recursion;

import java.util.Scanner;

public class StringPalindrom {

    static String palindrom(String str,int idx){
        // halting case || base case
        if(idx == str.length()){
            return "";
        }
         
        // String ans = palindrom(str, idx+1);
        // return ans + str.charAt(idx);
        return palindrom(str, idx+1) + str.charAt(idx);

    }

  static boolean palindrom2(String str,int l,int r){
    if(l >= r){
        return true;
    }

//     if(str.charAt(l) != str.charAt(r)){
//         return false;
//     }
//     return palindrom2(str, l+1,r-1);
       return (str.charAt(l) == str.charAt(r)) && palindrom2(str, l+1, r-1);
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String str = sc.nextLine();
        String ans = palindrom(str,0);
        if(ans.equals(str)){
            System.out.printf("%s is plaindrom.",str);
        }
        else{
            System.out.printf("%s is not palindrom.",str);
        }
        System.out.println();
        boolean ans2 = palindrom2(str,0,str.length()-1);
        System.out.println(ans2);

        sc.close();

    }
}
