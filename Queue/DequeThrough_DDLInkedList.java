package Queue;

public class DequeThrough_DDLInkedList {
    static public class Node{
        Node prev;
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    static public class Deque{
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
                    temp.prev = tail;
                    tail = temp;
                }
                size++;
          }

          public void addFirst(int data){
            Node temp = new Node(data);
            if(size == 0){
                head = temp;
                tail = temp;
            }
            else{
               temp.next = head;
               head.prev = temp;
               head = temp;
            }
            size++;
      }

      public void addLast(int data){
        Node temp = new Node(data);
        if(size == 0){
            head = temp;
            tail = temp;
        }
        else{
            tail.next = temp;
            temp.prev = tail;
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

    public int removeFirst(){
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

        public int removeLast(){
            if(size == 0){
                System.out.println("Queue is Empty!");
                return -1;
            }
            else{
                int x = tail.data;
                tail = tail.prev;
                tail.next = null;
                size--;
                return x;
            }
        
    }

    public int getFirst(){
        if(size == 0){
            System.out.println("Queue is Empty!");
            return -1;
        }
        return head.data;
    }

    public int getLast(){
        if(size == 0){
            System.out.println("Queue is Empty!");
            return -1;
        }
        return tail.data;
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
        Deque q = new Deque();
            q.add(1);
            q.addFirst(2);
            q.addLast(3);
            q.addFirst(4);
            q.addLast(5);
            q.display();
            q.remove();
            q.removeFirst();
            q.removeLast();
            q.display();
           System.out.println( q.getFirst());
           System.out.println( q.getLast());
          
      }
    
}
