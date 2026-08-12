package Recursion;
import java.util.ArrayList;
import java.util.Scanner;
public class SubsequencesOfString {
    
  static ArrayList<String> subse(String str){
    ArrayList<String> ans = new ArrayList<>();
    if(str.length() == 0){
        ans.add(" ");
        return ans;
    }
    char ch = str.charAt(0);
    ArrayList<String> smallans = subse(str.substring(1));
    for(String ss: smallans){
        ans.add(ss);
        ans.add(ch+ss);
    }
    return ans;
  
  }

  static void subse2(String str,String current){
    if(str.length() == 0){
        System.out.println(" ");
        return; 
    }
    char ch = str.charAt(0);
    String remString = str.substring(1);
    subse2(remString, current);
    subse2(remString, ch+current);

  }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();
        ArrayList<String> ans = subse(str);
        System.out.println(ans);
        subse2(str," ");
        sc.close();

    }
}
