package Stack;
public class Implement_Through_Arrays{
public static class Stack {
    int arr[] = new int[10];
    int idx = 0;
    void push(int val){
        if(idx == arr.length-1)
        {
            System.out.println("Stack Overflow.");
            return;
        }
        arr[idx] = val;
        idx++;
    }

    int pop(){
        int top = arr[idx-1];
        arr[idx-1] = 0;
        idx--;
        return top;
    }

    int peek(){
        if(idx == 0){
            System.out.print("Stack Underflow.");
            return -1;
        }
        return arr[idx-1];
    }

    boolean isEmpty(){
        if(idx == 0){
            return true;
        }
        return false;
    }

    boolean isFull(){
        if(idx == arr.length){
            return true;
        }
        return false;
    }

    void display(){
        for(int i=0;i<idx;i++){
            System.out.print(arr[i]+ " ");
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
      System.out.println("Empty: "+s.isEmpty());
      System.out.println("Full: "+s.isFull());


    }
}
