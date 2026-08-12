package Stack;

import java.util.Scanner;
import java.util.Stack;

public class DeleteAtanyPos {
    
     static void Deleteatanypos(Stack<Integer> st,int idx){
        Stack<Integer> sst = new Stack<>();
       
        while(st.size() > idx+1){
            sst.push(st.pop());
        }
        st.pop();
        while(sst.size() > 0){
            st.push(sst.pop());
        }   
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Through user input 
        Stack<Integer> st = new Stack<>();
        System.out.print("Enter a size: ");
        int n = sc.nextInt();
        System.out.print("Enter elements: ");
        for(int i=0;i<n;i++){
            int val = sc.nextInt();
            st.push(val);
        }
        System.out.print("Enter a index: ");
        int idx = sc.nextInt();
        System.out.print("Enter a value: ");
        Deleteatanypos(st,idx);
        System.out.println(st); 
        sc.close();
    }
}
