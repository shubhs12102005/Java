package SingleLinkedList;
// import java.util.*;
class MiddleReverse{

    public static class Node{
        int data;
        Node next;
      
        Node(int data){
            this.data = data;
        }
    }

    // static Node rev (Node head,int left,int right)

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

    // int left = 1,right = 4;
    // a = rev(a,left,right);
    // display(a);



}
}