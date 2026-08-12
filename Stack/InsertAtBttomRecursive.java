package Stack;

import java.util.Scanner;
import java.util.Stack;

public class InsertAtBttomRecursive {
    

     static void Insertatbottom(Stack<Integer> st,Stack<Integer> sst,int ele){
       if(st.size() == 0){
        st.push(ele);
        return;
       }
       sst.push(st.pop());
       Insertatbottom(st, sst, ele);
       st.push(sst.pop());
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
        System.out.print("Enter a element: ");
        int ele = sc.nextInt();
        Stack<Integer> sst = new Stack<>();
        System.out.println(st); 
        Insertatbottom(st,sst,ele);
        System.out.println(st); 
        sc.close();
    }
}
