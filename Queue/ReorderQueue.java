package Queue;
import java.util.*;
class ReorderQueue{

    /*
     * Ex,
     * Queue like this: (Note: Queue want to be with  even elements)
     * 1 2 3 4 5 6 7 8
     * 1 2 3 4 || 5 6 7 8
     *  ans: 1 5 2 6 3 7 4 8
     */

    static Queue<Integer> Reorder(Queue<Integer> q){
        Stack<Integer> st = new Stack<>();
        Stack<Integer> helper = new Stack<>();

        int half = q.size()/2;

        while(q.size() > half){
            st.push(q.remove());
        }
        System.out.println(st);

        while(q.size() > 0){
            helper.push(q.remove());
        }
        System.out.println(helper);

        while (st.size() > 0 && helper.size() > 0) {
            q.add(helper.pop());
            q.add(st.pop());
        }
        System.out.println(q);
        
        while(q.size() > 0){
            st.push(q.remove());
        }

        while (st.size() > 0) {
            q.add(st.pop());
        }
        return q;

    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q = Reorder(q);
        System.out.println(q);

    }
}