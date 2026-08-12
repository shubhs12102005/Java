package Stack;
import java.util.*;
public class Priting {

        // Method 1 - Through Extra stack
    static void display(Stack<Integer> st){
        Stack<Integer> sst = new Stack<>();  // This i creared
        while (st.size() > 0) {
            int x = st.pop();
            sst.push(x);
        }
        while(sst.size() > 0){
            st.push(sst.pop());
        }
        System.out.println(st);
    }

    static void displayByRec(Stack<Integer> st){
        if(st.size() == 0) return;
        int top = st.pop();
        displayByRec(st);
        System.out.print(top+ " ");
        st.push(top);

    } 

    // Method 3 - Through the array
    static void displayByarray(Stack<Integer> st){
        int arr[] = new int[5];
        for(int i=arr.length-1;i>=0;i--){
            arr[i] = st.pop();
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
            st.push(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(5); //Manually Created
        st.push(6);
        st.push(2);
        st.push(8);
        st.push(9);
        // System.out.println(st); //Built-in function

       display(st);
       displayByarray(st);
       displayByRec(st);

    }
}
