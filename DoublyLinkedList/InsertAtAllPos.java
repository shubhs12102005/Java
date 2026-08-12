package DoublyLinkedList;

public class InsertAtAllPos {
    
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    static Node InsertAtBeg(Node head,int val){
        Node ptr = new Node(val);
        ptr.next = head;
        head.prev = ptr;
        head = ptr;
        return head;
    }

    static Node InsertAtEnd(Node head,Node tail,int val){
        Node ptr = new Node(val);
        tail.next = ptr;
        ptr.prev = tail;
        tail = ptr;
        return head;
    }

    static Node InsertAtpos(Node head,int idx,int value){
        Node ptr = new Node(value);
        Node temp = head;
        int i=1;
        while(i != idx-1){
            temp = temp.next;
            i++;
        }
        ptr.next = temp.next;
        temp.next.prev = ptr;
        temp.next = ptr;
        ptr.prev = temp;
        return head;
    }

    static void display(Node head){
        Node temp = head;
        while (temp != null) {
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

       
        // a = InsertAtBeg(a, 9);
        // a = InsertAtEnd(a,f, 10);
        a = InsertAtpos(a,1,23);
        display(a);

}
}
