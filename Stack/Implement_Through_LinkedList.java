package Stack;
public class Implement_Through_LinkedList {

    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }
    
    public static class Stack {
        Node head = null;
        int size = 0;

        void push(int val){
            Node x = new Node(val);
            x.next = head;
            head = x;
            size++;
        }

        int pop(){
            if(head == null){
                System.out.println("Stack Underflow.");
                return -1;
            }
            int top = head.data;
            head = head.next;
            size--;
            return top;
        }

        int peek(){
            return head.data;
        }

        boolean isEmpty(){
            if(head == null){
                return true;
            }
            return false;
        }

        int size(){
            return size;
        }

        void display(){
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data+ " ");
                temp = temp.next;
            }
            System.out.println();
        }

    }
        
        public static void main(String[] args) {
          Stack s = new Stack();
          s.push(6);
          s.push(7);
          s.push(8);
          s.pop();
          System.out.println(s.peek());
          s.display();
          System.out.println(s.size());
          System.out.println("Empty: "+s.isEmpty());    
    
        }
}
