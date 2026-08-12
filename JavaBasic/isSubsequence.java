import java.util.*;
class isSubsequence{

    static boolean issubsequence(String s,String t){
        HashMap<Character, Integer> mp = new HashMap<>();
        for(int i=0;i<t.length();i++){
            Character ch = t.charAt(i);
            mp.put(ch, i);
        }
        for(int i=0;i<s.length();i++){
            Character ch = s.charAt(i);
            if(!mp.containsKey(ch)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "axc";
        String t = "abhgdc";
        System.out.println(issubsequence(s,t));
    }
}