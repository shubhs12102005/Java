package Queue;
import java.util.*;
public class Reverse_K_elements {

      static void reverse(Queue<Integer> q,int k,int n){
        Stack<Integer> st = new Stack<>();
       for(int i=0;i<k;i++){
        st.push(q.remove());
       }
       while(st.size() > 0){
        q.add(st.pop());
       }
       for(int i=0;i<n-k;i++){
        q.add(q.remove());
       }
       System.out.println(q);
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);  
        int k = 3;
        int n = q.size(); 
         reverse(q,k,n);    
    }

}


            