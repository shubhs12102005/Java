package Sorting;
import java.util.Scanner;
public class BubbleSort {

    // it is not optimised code it will take:
    // O(n2) at Best,average,worst case and 
    // O(1) space complexity
    static void bubble(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

     // it is Optimised code it will take:
    // O(n) at Best and O(n2) at average,worst case and 
    // O(1) space complexity
    static void bubble2(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            boolean flag = false;
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
            if(flag == false) return;
        }
    }
    
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter size of array: ");
       int n = sc.nextInt();
       int arr[] = new int[n];
       for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
       } 
       bubble2(arr);
       System.out.println("Sorted array: ");
       for(int i: arr){
        System.out.print(i+ " ");
       }
       sc.close();
    }
}
