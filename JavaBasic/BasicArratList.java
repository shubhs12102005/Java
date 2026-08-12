
import java.util.ArrayList;
 public class BasicArratList {
    public static void main(String[] args) {

// Declaration
    ArrayList<Integer> l1 = new ArrayList<>();  
// Insert an element 
    l1.add(1);
    l1.add(2);
    l1.add(3);
    l1.add(4);
    
// printing a element as single
// System.out.println(l1.get(0));
   
// Printing Through for loop
// for(int i=0;i<l1.size();i++){
//     System.out.println(l1.get(i));
//  }

// Printing Direct all list [1, 2, 3, 4]
    System.out.println(l1); 

//Adding a element in ith or between position [1, 9, 2, 3, 4]
       l1.add(1,9);
       System.out.println(l1);
    
// Change a element [1,10,2,3,4]
   l1.set(1, 10);  
   System.out.println(l1);

// Remove an element by its index  [1,2,3,4]
    l1.remove(1);
    System.out.println(l1);

// Remove an element by its number [1, 2, 4]
    l1.remove(Integer.valueOf(3));
    System.out.println(l1);

// Check whether the element existing or not in Arraylist 
    Boolean ans = l1.contains(Integer.valueOf(4));
    System.out.println(ans);

 // We can create Arraylist without specify wrapper classes like:- [Shubham, 18, 57.5]
   ArrayList n = new ArrayList<>();
   n.add("Shubham");
   n.add(18); 
   n.add(57.5);
   System.out.println(n);

    }

}
