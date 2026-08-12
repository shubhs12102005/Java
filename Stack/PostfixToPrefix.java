package Stack;
import java.util.*;
public class PostfixToPrefix {
    static String Prefix(String postfix){
        Stack<String> val = new Stack<>();
        for(int i=0;i<postfix.length();i++){
            char ch = postfix.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                String s = "" + ch;
                 val.push(s);
            }
            else{
                String val2 = val.pop();
                String val1 = val.pop();
                char o = ch;
                String t = o + val1 + val2 ;
                val.push(t);
             }
        }
       return val.peek();
    }
    public static void main(String[] args) {
        String postfix = "953+4*6/-";  //Output: -9/*+5346
        System.out.println(Prefix(postfix));
    }

}
