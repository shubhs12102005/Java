package Recursion;
import java.util.Scanner;;

public class sumOfarray {

    static int PrintArray(int arr[],int idx){
        if(idx == arr.length-1){
            return arr[idx];
        }
        int ans = PrintArray(arr, idx+1);
        return ans + arr[idx];
    }
    public static void main(String[] args) {  
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = sc.nextInt();
    System.out.print("Enter "+n+" numbers : ");
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
    }
  int ans =  PrintArray(arr,0);
  System.out.println(ans);
  sc.close();
 
}

}
