package SingleLinkedList;
class EvenOdd{

    public static class Node{
        int data;
        Node next;
      
        Node(int data){  // Constructure for node data
           this.data = data;
        }
        
    }

    // It is on value of node and it takes extra space
   static Node evenodd(Node head){
        Node temp = head;
        Node o = new Node(-1);  //created one node for odd link nodes
        Node e = new Node(0); // created one node for link even nodes
        Node tempo = o;
        Node tempe = e;
        
     while(temp != null){
       Node a = new Node(temp.data);
        if(temp.data % 2 != 0){
            tempo.next = a;
            tempo = a;
            temp = temp.next;
        }
      else{
         tempe.next = a;
         tempe = a;
         temp = temp.next;
       }
   }
      tempo.next = e.next;
      return o.next;
 }

    static void display(Node temp){
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node a = new Node(2);   // Node class object with consttructure
        Node b = new Node(5);  
        Node c = new Node(4);  
        Node d = new Node(1); 
        Node e = new Node(3); 
        Node f = new Node(8); 

        a.next = b;   //Linking the nodes 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

         a = evenodd(a);
         display(a);
        
    }
}
