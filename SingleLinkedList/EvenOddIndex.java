package SingleLinkedList;
public class EvenOddIndex {
    
    public static class Node{
        int data;
        Node next;
      
        Node(int data){  // Constructure for node data
           this.data = data;
        }
        
    }

    // Method 1 not using any extra space 
    static Node evenoddindex(Node head){
        if(head == null) return head;
        Node odd = head;
        Node even = head.next;
        Node evenhead = even;
        while(even != null && even.next != null){
            odd.next = odd.next.next;
            odd = odd.next;

            even.next = even.next.next;
            even = even.next;
        }
        odd.next = evenhead;
        return head;   
   }

    // Method 1 not using any extra space 
    static Node evenoddindex2(Node head){
        if(head == null) return head;
        Node odd = head;
        Node even = head.next;
       Node odd1 = new Node(0);
       Node even1 = new Node(0);
       Node tempo = odd1;
       Node tempe = even1;
       while(even != null && even.next != null){
        int odata = odd.data;
        Node a = new Node(odata);
        tempo.next = a;
        tempo = a;
        odd.next = odd.next.next;

        int edata = even.data;
        Node b = new Node(edata);
        tempe.next = b;
        tempe = b;
        even.next = even.next.next;
       }
      tempo.next = even1.next;
      return head;

   }


    static void display(Node temp){
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node a = new Node(2);   // Node class object with constructure
        Node b = new Node(5);  
        Node c = new Node(4);  
        Node d = new Node(1); 
        Node e = new Node(3); 
        Node f = new Node(8); 

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

         a = evenoddindex2(a);
         display(a);
        
    }

}
