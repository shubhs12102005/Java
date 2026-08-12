package Stack;
import java.util.*;
public class NextGreaterNumber{

    static void display(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }

    // By array:
    // Time complexity = O(n) && Space complexity = O(1);
    static int[] Byarray(int[] arr){
        int[] ans = new int[arr.length];
        ans[arr.length-1] = -1;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] > arr[i]){
                    ans[i] = arr[j];
                    break;
                }
                else{
                    ans[i] = -1;
                }
            }
        }
        return ans;
    }

    // By Stack:
    // Time complexity = O(n) && Space complexity = O(n);
    static int[] ByStack(int[] arr){
        int[] ans = new int[arr.length];
        ans[ans.length-1] = -1;
        Stack<Integer> st = new Stack<>();
        st.push(arr[arr.length-1]);
        for(int i=arr.length-2;i>=0;i--){
            while (st.size() > 0 && st.peek() < arr[i]) {
                st.pop();
            }
            if(st.size() == 0){
                ans[i] = -1;
            }
            else{
                ans[i] = st.peek();
            }
            st.push(arr[i]);

        }
        return ans;
    }

    static int[] ByStack2(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i=1;i<arr.length;i++){
            if(arr[i] < arr[st.peek()]) {
                st.push(i);
            }
            if(st.size() == 0){
                ans[i] = -1;
            }
            while (st.size() > 0 && arr[i] > arr[st.peek()]) {
                ans[st.peek()] = arr[i];
                st.pop();
              
             if(st.size() == 0){
                st.push(i);
              }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,5,3,2,1,6,3,4};
        int[] ans = ByStack2(arr);
        display(ans);

    }
}