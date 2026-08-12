package Queue;

public class QueueImplementation_Array {

   static public class queueArray{
        int r = -1,f = -1;
        int arr[] = new int[10];
        int size = 0;

        public void add(int val){
            if(r == arr.length-1){
                System.out.print("Queue is full.");
                return;
            }

            if(size == 0){
                f = r = 0;
                arr[0] = val;
            }
          
            else{
                arr[++r] = val;
            }
            size++;
        }

        public int remove(){
            if(size == 0){
                System.out.print("Queue is Empty.");
                return -1;
            }
            int x = arr[f];
            f++;
            size--;
            return x;
        }

        public int peek(){
            if(size == 0){
                System.out.print("Queue is Empty.");
                return -1;
            }
            return arr[f];
        }

        public void display(){
            for(int i=f;i<=r;i++){
                System.out.print(arr[i]+ " ");
            }
            System.out.println();
        } 

    }
    
    public static void main(String[] args) {
        queueArray q = new queueArray();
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
