package SingleLinkedList;
public class ReverseNodes {
    
    public static class Node{
        int data;
        Node next;
      
        Node(int data){
            this.data = data;
        }
    }

    // It is Recursive method and reversing a original list
    static Node Recrev(Node head){
        if(head.next == null) return head;
        Node newhead = Recrev(head.next);
        head.next.next = head;
        head.next = null;
        return newhead;  

    }

     // It is Iterative method and reversing a original list
     static Node Iterev(Node head){
        Node curr = head;
        Node prev = null;
        Node after = null;
        while(curr != null){
            after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }
        return prev;
    }

    static void display(Node temp){
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;

        a = Iterev(a);
        display(a);



    }
}
