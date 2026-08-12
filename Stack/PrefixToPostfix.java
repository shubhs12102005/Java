package Stack;
import java.util.*;
public class PrefixToPostfix {
    static String Postfix(String prefix){
        Stack<String> val = new Stack<>();
        for(int i=prefix.length()-1;i>=0;i--){
            char ch = prefix.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                String s = "" + ch;
                 val.push(s);
            }
            else{
                String val1 = val.pop();
                String val2 = val.pop();
                char o = ch;
                String t = val1 + val2 + o;
                val.push(t);
             }
        }
       return val.peek();
    }
    public static void main(String[] args) {
        String prefix = "-9/*+5346";  //output : 953+4*6/-
        System.out.println(Postfix(prefix));
    }

}
