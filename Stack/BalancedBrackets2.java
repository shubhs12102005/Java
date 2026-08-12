package Stack;
import java.util.*;
public class BalancedBrackets2 {

    static boolean isBalanced(String str){
        Stack<Character> st = new Stack<>();
        int opening = 0;
        int closing = 0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == ')'){
                closing++;
            }
        }
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == '('){
                st.push('(');
                opening++;
            }
            else{
                if(st.size() == 0){
                    System.out.println("Minimum Possiblity: "+opening);
                    System.out.println("Minimum Possiblity: "+closing);
                  return false;
                }
                if(st.peek()=='('){
                 st.pop(); 
                 opening--;
                 closing--;
            }
        }
        }
       if(st.size() == 0) return true;
       System.out.println("Minimum Possiblity: "+opening);
       System.out.println("Minimum Possiblity: "+closing);
       return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(isBalanced(str));
        sc.close();
    }
}

