package Queue;

public class CircularQueueThrough_Arrays {
    static public class CQueueArray{
        int f = -1;
        int r = -1;
        int size = 0;
        int arr[] = new int[5];

        public void add(int val) throws Exception{
            if(size == arr.length){
                throw new Exception("Queue is full.");
            }
            else if(size == 0){
                f = r = 0;
                arr[0] = val;
            }
            else if(r < arr.length-1){
                arr[++r] = val;
            }
            else if(size == arr.length-1){
                r = 0;
                arr[0] = val;
            }
           
            size++;
        }

        public int remove() throws Exception{
            if(size == 0){
                throw new Exception("Queue is Empty");
            }
            else {
                int val = arr[f];
                if(f == arr.length-1) f = 0;
                else f++;
                size--;
                return val;
            }
        }

        public int peek() throws Exception{
            if(size == 0){
                throw new Exception("Queue is Empty");
            }
            return arr[f];
        }

        public boolean isEmpty(){
            if(size == 0){
                return true;
            }
            return false;
        }

        public void display(){
            if(f < r){
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+ " ");
                }
                System.out.println();
            }
            else{
                for(int i=f;i<arr.length;i++){
                    System.out.print(arr[i]+ " ");
                }
                for(int i=0;i<=r;i++){
                    System.out.print(arr[i]+ " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) throws Exception{
        CQueueArray q = new CQueueArray();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        q.remove();
        System.out.println(q.peek());
        q.add(6);
        q.display();

        //Proper Array is Look like:
        for(int i=0;i<q.arr.length;i++){
            System.out.print(q.arr[i]+ " ");
        }

    }
}
