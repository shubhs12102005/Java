package Stack;
import java.util.*;
public class MaximumSliding_Window {

    static void PrintArray(int ans[]){
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+ " ");
        }
    }
    // Method 1
    // Time Comlexity: O(n*k)
    static int[] MaxSlidingWindow(int arr[],int k){
        int n = arr.length;
        int ans[] = new int[n-k+1];
        int t = 0;
        for(int i=0;i<n-k+1;i++){
            int max = Integer.MIN_VALUE;
            for(int j=i;j<i+k;j++){
                max = Math.max(max, arr[j]);
            }
            ans[t++] = max;
        }
        return ans;

    }

    // Method 2
    // Time Complexity: O(n)
    static int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        int ans[] = new int[n-k+1];
        int t = 0;
        int nge[] = new int[n];
        Stack<Integer> st = new Stack<>();
        st.push(n-1);
        nge[n-1] = n;
        for(int i=n-2;i>=0;i--){
            while(st.size() > 0 && nums[i] > nums[st.peek()]){
             st.pop();
            }
            if(st.size() == 0) nge[i] = n;
            else nge[i] = st.peek();
            st.push(i);
        }

        int j=0;
        for(int i=0;i<n-k+1;i++){
            if(j >= i+k) j = i;
            int max = nums[j];
            while(j < i+k){
                max = nums[j];
                j = nge[j];
            }
            ans[t++] = max;
        }
        return ans;
    }

    public static void main(String[] args) {
         int arr[] = {1,3,-1,-3,5,3,6,7}; 
         /*Ex, 1,3,-1,-3,5,3,6,7
               3 3 5 5 6 7
               3 size of sliding Window is there which is moving forward by 1.
          */

         int k = 3;
         int ans[] = maxSlidingWindow2(arr,k);
         PrintArray(ans);
    }
}
