package SingleLinkedList;

public class DeleteFromEnd {

    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    // Method 1
    static Node Delete(Node head,int n){
        Node temp = head;
        int size = 0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
     int steps = size - n;  
     if(steps == 0) return head.next;  // Hepls to delete head element
     temp = head;
     for(int i=1;i<steps;i++){
        temp = temp.next;
     }
     temp.next = temp.next.next;
     return head;
       
    }

    static Node Delete2(Node head,int n){
        Node temp = head;
        int size = 0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        int steps = size-n;   
        if(steps == 0) return head.next; // It will delete 1st or head element
        Node slow = head;
        Node fast = head;
        for(int i=1;i<=n;i++){
            fast = fast.next;
        }
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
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
         a = Delete2(a,4);
        display(a);    // Displaying the list after insertion
    
      }
}
