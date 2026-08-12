package DoublyLinkedList;
public class PrintingByForwardAndBackward {
    
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    static void display(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void Revdisplay(Node tail){
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data+ " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    static void Random(Node random){
        Node temp = random;  //In this random node is given
        while(temp.prev != null){  //First it will go to head node
            temp = temp.prev;
        }
        while (temp != null) {   //Then it wll printing all nodes by forwarding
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
        Node f = new Node(6);

        a.prev = null;
        a.next = b;  
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = f;
        f.prev = e;

        display(a);
        Revdisplay(f);
        Random(c);
    }
}
