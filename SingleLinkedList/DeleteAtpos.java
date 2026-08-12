package SingleLinkedList;

public class DeleteAtpos {

    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    static Node Deleteatpos(Node head,int idx){
        if(idx == 0){   //It will insert at Beg position
           head = head.next;
           return head;
        }
        else{
        Node ptr = head;
        int i=0;   // Method 2
        while(i != idx-1){
            ptr = ptr.next;
            i++;
        }
        ptr.next = ptr.next.next;
    }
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
         a = Deleteatpos(a,2);
        display(a);    // Displaying the list after insertion
    
      }
}
