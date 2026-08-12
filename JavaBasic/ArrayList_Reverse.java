import java.util.ArrayList;
import java.util.Collections;
public class ArrayList_Reverse {
   public static void main(String[] args) {
     ArrayList<Integer> list = new ArrayList<>();
     list.add(7);
     list.add(2);
     list.add(9);
     list.add(3);
     list.add(5);

     System.out.println("Original array: "+list);
     Collections.sort(list);
     System.out.println("Ascending sorted array: "+list);
     Collections.sort(list,Collections.reverseOrder());
     System.out.print("Decending sorted array: "+list);
      
   }
    
}
