package Recursion;
import java.util.Scanner;

public class MaxInArray {

    static int PrintArray(int arr[],int idx){
        if(idx == arr.length-1){
            return arr[idx];
        }
      int ans = PrintArray(arr, idx+1);
     return Math.max(ans, arr[idx]);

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
System.out.println(PrintArray(arr,0));
sc.close();

}

}
