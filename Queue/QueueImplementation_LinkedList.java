package Queue;
public class QueueImplementation_LinkedList {
   static public class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

   static public class LLimplementation {
        Node head = null;
        Node tail = null;
        int size = 0;
        
        public void add(int data){
            Node temp = new Node(data);
            if(size == 0){
                head = temp;
                tail = temp;
            }
            else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        } 

        public int remove(){
            if(size == 0){
                System.out.println("Queue is Empty!");
                return -1;
            }
            else{
                int x = head.data;
                head = head.next;
                size--;
                return x;
            }
            
        }

        public int peek(){
            if(size == 0){
                System.out.println("Queue is Empty!");
                return -1;
            }
            return head.data;
        }

        public boolean isEmpty(){
            if(size == 0){
                return true;
            }
            return false;
        }

        public void display(){
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data+ " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        LLimplementation q = new LLimplementation();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        q.remove();
        System.out.println(q.peek());
        q.display();

    }
}
