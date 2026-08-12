package Stack;
import java.util.*;
public class InfixToPreFix {
    
    static void infix(String infix){
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for(int i=0;i<infix.length();i++){
            char ch = infix.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                String s = "" + ch;
                val.push(s);
            }
            else if(op.size() == 0 || ch =='(' || op.peek() == '(') op.push(ch);
            else if(ch == ')'){
                while (op.peek() != '(') {
                    String val2 = val.pop();
                    String val1 = val.pop();
                    char o = op.pop();
                    String str = o + val1 + val2;
                    val.push(str);
                }
                op.pop();
            }
            else{
                if(ch == '+' || ch == '-'){
                    String val2 = val.pop();
                    String val1 = val.pop();
                    char o = op.pop();
                    String str = o + val1 + val2;
                    val.push(str);
                    op.push(ch);
                 }
            }
            if(ch == '*' || ch == '/'){
                if(op.peek() == '*' || op.peek() == '/'){
                    String val2 = val.pop();
                    String val1 = val.pop();
                    char o = op.pop();
                    String str = o + val1 + val2;
                    val.push(str);
                    op.push(ch);
                }
                else{
                    op.push(ch);
                }
            }
        }

            while (val.size() > 1) {
                String val2 = val.pop();
                String val1 = val.pop();
                char o = op.pop();
                String str = o + val1 + val2;
                val.push(str);
            }
            String prefix = val.pop();
            System.out.print(prefix);
    } 

    public static void main(String[] args) {
        String infix = "9-(5+3)*4/6";  // Ans : -9/*5346
        infix(infix);
    }

}
