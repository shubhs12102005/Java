package Stack;
import java.util.*;
public class BalancedAllBrackets {

    static boolean isBalanced(String str){
        Stack<Character> st = new Stack<>();
        for(int i=0;i<str.length();i++){
            int n = str.length();
            if(n % 2 != 0){
                return false;
            }
            char ch = str.charAt(i);
            if(ch == '('){
                st.push('(');
            }
            else if(ch == '{'){
                st.push('{');
            }
           else if(ch == '['){
                st.push('[');
            }
            else{
                if(st.size() == 0) return false;
                else if(ch == ')' && st.peek()=='(') st.pop();
                else if(ch == '}' && st.peek()=='{') st.pop();
                else if(ch == ']' && st.peek()=='[') st.pop();

            }
        }
        if(st.size() == 0) return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(isBalanced(str));
        sc.close();
    }
}
