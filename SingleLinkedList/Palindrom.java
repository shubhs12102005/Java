package SingleLinkedList;
public class Palindrom {
    public static class Node{
        int data;
        Node next;
      
        Node(int data){
            this.data = data;
        }
    }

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
    
     static boolean isPalindrome(Node head) {
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = Iterev(slow.next);
        Node h1 = head;
        Node h2 = slow.next;
        while(h2 != null){
            if(h1.data != h2.data) return false;
            h1 = h1.next;
            h2 = h2.next;
        } 
        return true;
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
        Node d = new Node(5);
        Node e = new Node(2);
        Node f = new Node(1);

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
      
        System.out.println(isPalindrome(a));
    // display(h1);
    }
}
