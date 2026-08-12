package Queue;
import java.util.*;
class Deque_BuiltIn{

    /*
      Deque Built-in Functions:
      de.addLast();
      de.addFirst();
      de.removeFist();
      de.removeLast();
      de.display();
      de.getFirst();
      de.getLast();
    */

    public static void main(String[] args) {
        Deque<Integer> dq = new LinkedList<>();
        dq.addLast(1);
        dq.addLast(2);
        dq.addLast(3);
        dq.addLast(4);
        System.out.println(dq);       
    }
}