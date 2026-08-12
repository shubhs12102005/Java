package DoublyLinkedList;
import java.util.Scanner;
public class MinimaAndMaxima {
    
    public static class Node{
        Node prev;
        int data;
        Node next;
    }

    static void MinMax(Node head){
        Node temp = head.next;
        Node maxima = null;
        Node minima = null;

        while(temp.next != null){
            if(temp.data > temp.prev.data && temp.data > temp.next.data){
                maxima = temp;
                temp = temp.next;
            }
            else if(temp.data < temp.prev.data && temp.data < temp.next.data){
                minima = temp;
                temp = temp.next;
            }
            else{
                temp = temp.next;
            }
        }
            System.out.println("Maxima: "+maxima.data);
            System.out.println("Manima: "+minima.data);
           Node temp1 = maxima;
           int size = 1;
           while(temp1 != minima){
                size++;
                temp1 = temp1.next;
           }
        System.out.println("Size: "+size);

    }

    static void display(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
  
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Node head = null;  
    Node curr = null;
    System.out.print("Enter a size: ");
    int n = sc.nextInt();
    for(int i=0;i<n;i++){
        System.out.printf("Enter a %d node: ",i+1);
       int value = sc.nextInt();

       Node newnode = new Node();
       newnode.data = value;
       newnode.prev = null;
       newnode.next = null;

       if(head == null){
        head = newnode;
       }
       else{
        curr.next = newnode;
        newnode.prev = curr;
       }
       curr = newnode;

    }
    // Max(head);
    // Min(head);
    MinMax(head);
    sc.close();
    }

}
