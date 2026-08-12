package Recursion;
import java.util.List;
import java.util.ArrayList;

public class Subsequence_Permutation {

    static void PrintPer(String str, String t,List<String> l){
        if(str.equals("")){
           l.add(t);
            return;
        }

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            String left = str.substring(0,i);
            String right = str.substring(i+1);
            String rem = left + right;
            PrintPer(rem, t+ch,l);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        List<String> l = new ArrayList<>();
        PrintPer(str,"",l);

        for(String s: l){
            System.out.println(s);
        }
    }
    
}
