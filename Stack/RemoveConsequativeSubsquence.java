package Stack;
import java.util.*;
public class RemoveConsequativeSubsquence {

    static int[] consequate(int arr[]){
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            if(st.size() == 0 || st.peek() != arr[i]){
                st.push(arr[i]);
            }
            if(st.peek() == arr[i]){
                if(i==arr.length-1 || arr[i] != arr[i+1]){
                    st.pop();
                }
            }
         }
         int brr[] = new int[st.size()];
         for(int i=brr.length-1;i>=0;i--){
            brr[i] = st.pop();
         }
         return brr;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.printf("Enter %d elements: ",n);
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int ans[] = consequate(arr);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+ " ");
        }
        sc.close();
    }
}
