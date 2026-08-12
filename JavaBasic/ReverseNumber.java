import java.util.*;
public class ReverseNumber{

    // Straight forward method
    static int method1(int input){
        int rem = 0,reverse = 0;
        while(input != 0){
            rem = input % 10;
            reverse = reverse * 10 + rem;
            input = input / 10;
        }
        return reverse;
    }

    // This method happens by stack by converting int to String
    static String method2(int input){
        Stack<Character> st = new Stack<>();
         String str = "" + input;
        // int rem = 0;
        String reverse = "";
       for(int i=0;i<str.length();i++){
           char ch = str.charAt(i);
           st.push(ch);
       }
       while(st.size() > 0){
         reverse += st.pop();
       }
      return reverse;
           
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int input = sc.nextInt();
        System.out.println(method1(input));
        System.out.println(method2(input));
        sc.close();
    }
}