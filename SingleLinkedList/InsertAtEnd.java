package SingleLinkedList;
public class InsertAtEnd {

   public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    // Method 1
  static Node Insertatend(Node head,int val){  // Time complexity is O(n)
             Node temp = new Node(val);
             Node ptr = head;
             while(ptr.next != null){
                ptr = ptr.next;
             }
             ptr.next = temp;
             return head;
      }

      // Method 2
//       public static class insertatend{  // Time complexity is O(1)
//         Node head = null;
//         Node tail = null; 
//         void Insertatend2(int val){ 
//           Node temp = new Node(val);
//         if(head == null){
//            head = temp;
//       }
//       else{
//         tail.next = temp;
//       }
//       tail = temp;
//  }
// }

 

static void display(Node temp){
    while(temp != null){
        System.out.print(temp.data+ " ");
        temp = temp.next;
    }
    System.out.println();
}
 public static void main(String[] args) {
    Node a = new Node(1);   // Node class object with consttructure
    Node b = new Node(2);  
    Node c = new Node(3);  
    Node d = new Node(4); 

    a.next = b;   //Linking the nodes 
    b.next = c;
    c.next = d;
    display(a);  //Displaying the list before insert
     a = Insertatend(a,5);
    display(a);    // Displaying the list after insertion

  }
    
}
