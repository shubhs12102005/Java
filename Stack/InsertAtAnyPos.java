package Stack;
import java.util.*;
public class InsertAtAnyPos {

    static void Insertatany(Stack<Integer> st,int idx,int val){
        Stack<Integer> sst = new Stack<>();
       
        while(st.size() > idx){
            sst.push(st.pop());
        }
        st.push(val);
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
        int val = sc.nextInt();
        System.out.println(st); 
        Insertatany(st,idx,val);
        System.out.println(st); 
        sc.close();
    }
}



