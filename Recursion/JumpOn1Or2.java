package Recursion;
import java.util.Scanner;
public class JumpOn1Or2 {

    static int jump(int arr[],int idx){
        if(idx == arr.length-1){
            return 0;
        }
        int opt1 = jump(arr, idx+1) + Math.abs(arr[idx+1] - arr[idx]);
        if(idx == arr.length-2){
            return opt1;
        }
        int opt2 = jump(arr, idx+2) + Math.abs(arr[idx+2] - arr[idx]);
        return Math.min(opt1, opt2);
    
    } 

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int arr[]={10,30,40,20};
      System.out.print(jump(arr,0));
      sc.close();
    }
    
}
