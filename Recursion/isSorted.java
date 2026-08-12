package Recursion;

import java.util.Scanner;

public class isSorted {
    static boolean IsSorted(int arr[],int idx){

        if(idx == arr.length){
            return true;
        }
        if(arr[idx] < arr[idx-1]){
            return false;
        }
    
        return IsSorted(arr, idx+1);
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
  System.out.println(IsSorted(arr,1));
  sc.close();
 
    
}
}
