package SingleLinkedList;

public class MiddleNode {

    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    // Method 1
    static Node middleRight(Node head){    // It will give Right side middle
      if(head.next == null) return null;
      Node slow = head;
      Node fast = head;
      while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
      }
      return slow;
    }

    // Method 2
    static Node middleLeft(Node head){    // It will give Left side middle
        if(head.next == null) return null;
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next != null){
          slow = slow.next;
          fast = fast.next.next;
        }
        return slow;
      }

    //   Method 3
      static Node middle(Node head){    // It is a simple method to do
        if(head.next == null) return null;
        Node temp = head;
        int size = 0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        int mid = size/2;
        temp = head;
        for(int i=1;i<=mid;i++){
            temp = temp.next;
        }
      return temp;
      }

        public static void main(String[] args) {
        Node a = new Node(1);   // Node class object with consttructure
        Node b = new Node(2);  
        Node c = new Node(3);  
        Node d = new Node(4); 
        Node e = new Node(5); 
        Node f = new Node(6); 
        Node g = new Node(7); 

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;

         Node m = middle(a);
         System.out.println(m.data);
    
      }
}
