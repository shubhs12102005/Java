package SingleLinkedList;

public class Intersection {

    public static class Node{
        int data;
        Node next;

        Node(int data){
         this.data = data;
        }
    }

    static void intersection(Node head1,Node head2){
        Node temp1 = head1;
        int size1 = 0;
        while(temp1 != null){
            size1++;
            temp1 = temp1.next;
        }
        Node temp2 = head2;
        int size2 = 0;
        while(temp2 != null){
            size2++;
            temp2 = temp2.next;
        }
        temp1 = head1;
        temp2 = head2;
        int steps = size1 - size2;
        if(size1 > size2){
        for(int i=1;i<= steps;i++){
          temp1 = temp1.next;
        }
    }
    else{
        for(int i=1;i<= steps;i++){
            temp2 = temp2.next;
          }
 }
        while(temp1.data != temp2.data){
            temp1 = temp1.next;
             temp2 = temp2.next;
        }
        System.out.println("Intersection Node: "+temp1.data);

    }

    static void display(Node temp){
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(87);   // Node class object with consttructure
        Node b = new Node(100);  
        Node c = new Node(13);  
        Node d = new Node(4); 
        Node e = new Node(5); 
        Node f = new Node(12); 
        Node g = new Node(10); 

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;

        Node a2 = new Node(90);   // Node class object with consttructure
        Node b2 = new Node(9);  
    
        a2.next = b2;   //Linking the nodes 
        b2.next = e;

        display(a);  //Displaying the list before insert
        intersection(a,a2);
    
      }
}

    

