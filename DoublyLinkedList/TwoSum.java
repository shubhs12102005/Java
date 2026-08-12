package DoublyLinkedList;
public class TwoSum {
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    static void twosum(Node head,int target){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node temp2 = head;
        while(temp2 != temp){
            if(temp2.data + temp.data == target){
             System.out.printf("%d + %d = %d",temp2.data,temp.data,target);
             break;
            }
            else if(temp2.data + temp.data > target) temp = temp.prev;
            else 
             temp2 = temp2.next;
       }
    }

  
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(8);
        Node f = new Node(8);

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

        twosum(a,7);   
    }

}
