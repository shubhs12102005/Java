package DoublyLinkedList;

public class DeleteAtAll {
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    static Node DeleteAtBeg(Node head){
       head = head.next;
       head.prev = null;
       return head;
    }

    static Node DeleteAtEnd(Node head){
       Node temp = head;
       while (temp.next != null) {
        temp = temp.next;
       }
       temp.prev.next = null;
       return head;

    }

    static Node DeleteAtpos(Node head,int idx){
        Node temp = head;
        int i=0;
        while(i != idx-1){
            temp = temp.next;
            i++;
        }
       temp.next = temp.next.next;
       temp.next.prev = temp;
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

        // a = DeleteAtBeg(a);
        // a = DeleteAtEnd(a);
        a = DeleteAtpos(a,3);
        display(a);

}

}
