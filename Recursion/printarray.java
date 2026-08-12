package Recursion;
import java.util.Scanner;;
public class printarray {

    static void PrintArray(int arr[],int idx){
        if(idx == arr.length){
            return;
        }
        System.out.print(arr[idx]);
        PrintArray(arr, idx+1);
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
    PrintArray(arr,0);
    sc.close();
 
}
}