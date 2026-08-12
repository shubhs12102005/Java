package SingleLinkedList;

public class Length {
    
    public static class Node{
        int data;
        Node next;
      
        Node(int data){  // Constructure for node data
           this.data = data;
        }   
    }

    static int length(Node temp){
        int count = 0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;    
    }

 public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);

        n1.next = n2;  // Linking nodes 
        n2.next = n3;
        System.out.println(length(n1)); 
    }
}
