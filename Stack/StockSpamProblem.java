package Stack;
import java.util.*;
public class StockSpamProblem {

    static void display(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }

    
     // By Stack:
    // Time complexity = O(n) && Space complexity = O(n);
    static int[] ByStack(int[] arr){
        int[] ans = new int[arr.length];
        ans[0] = 1;
        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i=1;i<arr.length;i++){
            while (st.size() > 0 && arr[st.peek()] < arr[i]) {
                st.pop();
            }
            if(st.size() == 0){
                ans[i] = 1;
            }
            else{
                ans[i] = i - st.peek();
            }
            st.push(i);
     }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,5,8,4,2};
        int[] ans = ByStack(arr);
        display(ans);

    }

    
}
