package SingleLinkedList;

public class DeleteMiddleNode {
    
    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    // Method 1
    static Node middleRight(Node head){    // It will Delete Right side middle
      if(head.next == null) return null;
      Node slow = head;
      Node fast = head;
      while(fast.next.next != null && fast.next.next.next != null){
        slow = slow.next;
        fast = fast.next.next;
      }
      slow.next = slow.next.next;
      return head;
    }

    // Method 2
    static Node middleLeft(Node head){    // It will Delete Left side middle
        if(head.next == null) return null;
        Node slow = head;
        Node fast = head;
        while(fast.next.next.next != null && fast.next.next.next.next != null){
          slow = slow.next;
          fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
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
        for(int i=1;i<mid;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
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
        Node a = new Node(1);   // Node class object with consttructure
        Node b = new Node(2);  
        Node c = new Node(3);  
        Node d = new Node(4); 
        Node e = new Node(5); 
        Node f = new Node(6); 

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        a = middle(a);
         display(a);
      }

}
