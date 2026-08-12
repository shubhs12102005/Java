package SingleLinkedList;

public class SimplePrinting {

   static void display(Node temp){
        while(temp != null){
            System.out.println(temp.data+ " ");
            temp = temp.next;
        }
    }
    public static class Node{
        int data;
        Node next;
      
        Node(int data){
           this.data = data;
        }
        
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);

        n1.next = n2;  // Linking nodes 
        n2.next = n3;
        display(n1);


    }
}
