package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

class BulidInQueue{

    /*
     * Built In Functions: 
     * q.add(1);
     * q.remove() || q.poll();
     * q.peek();
     * q.size();
     */

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> helper = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

      while(q.size() > 0){
        System.out.print(q.peek()+ " ");
        helper.add(q.remove());
       
      }

      while(helper.size() > 0){
        q.add(helper.remove());
      }
    }
}