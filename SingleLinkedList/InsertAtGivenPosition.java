package SingleLinkedList;

public class InsertAtGivenPosition {

    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    static Node Insertatpos(Node head,int idx,int val){
        Node temp = new Node(val);
        if(idx == 0){   //It will insert at Beg position
            temp.next = head;
            head = temp;
            return temp;
        }
        Node p = head;
        int i=0;
        while(i != idx-1){
            p = p.next;
            i++;
        }
        temp.next = p.next;
        p.next = temp;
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
    
        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        display(a);  //Displaying the list before insert
        a = Insertatpos(a,0,7);
        display(a);    // Displaying the list after insertion
    
      }
  
}
