package DoublyLinkedList;

public class Palindrom {
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    static boolean isPalindrom(Node head){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node temp2 = head;
        while(temp2 != temp){
            if(temp2.data != temp.data) return false;
            temp2 = temp2.next;
            temp = temp.prev;
        }
        return true;

    }
    
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(3);
        Node e = new Node(2);
        Node f = new Node(1);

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

     System.out.println(isPalindrom(a));
    }
}
