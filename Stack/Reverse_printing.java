package Stack;
import java.util.*;

public class Reverse_printing {

    // Method 1 - Through Extra stack
    static void displayrev(Stack<Integer> st){
           Stack<Integer> sst = new Stack<>();  // This i creared
           while (st.size() > 0) {
               int x = st.pop();
               sst.push(x);
           }
           System.out.println(sst);
    }

     // Method 2 - Through the array
    static void displayrevarray(Stack<Integer> st){
        int arr[] = new int[5];
        for(int i=arr.length-1;i>=0;i--){
            arr[i] = st.pop();
        }
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+ " ");
            st.push(arr[i]);
        }
 }

    static void  displayrecursive(Stack<Integer> st){
        if(st.size() == 1) return;
        int top = st.pop();
        displayrecursive(st);
        Insertatbottom(st,top);
        // System.out.println(st);
    }

    static void Insertatbottom(Stack<Integer> st,int top){
        Stack<Integer> sst = new Stack<>();
        while(st.size() > 0){
            sst.push(st.pop());
        }
        st.push(top);
     }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(5); //Manually Created
        st.push(6);
        st.push(2);
        st.push(8);
        st.push(9);

        // displayrev(st);
        // displayrevarray(st);
        displayrecursive(st);
        
    }
}

