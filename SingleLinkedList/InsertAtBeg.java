package SingleLinkedList;
public class InsertAtBeg {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

static Node insertatbeg(Node head,int val){
    Node ptr = new Node(val);
    ptr.next = head;
    head = ptr; 
    return ptr;
}

    static void display(Node temp){
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    

    public static void main(String[] args) {
        Node l1 = new Node(2);  //Creating nodes through objects and by constructure 
        Node l2 = new Node(3);
        Node l3 = new Node(4);
        Node l4 = new Node(5);

        l1.next = l2;  //Linking nodes
        l2.next = l3;
        l3.next = l4;

        display(l1);   //Before Insertion
        l1 = insertatbeg(l1,1);  //Inserting
        display(l1);  //After Insertion

    }
    
}
