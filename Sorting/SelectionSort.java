package Sorting;
import java.util.Scanner;
public class SelectionSort {

    // Through min value
static void selection(int arr[]){
    for(int i=0;i<arr.length-1;i++){
        int min = Integer.MAX_VALUE;
        int minidx = -1;
        for(int j=i;j<=arr.length-1;j++){
            if(min > arr[j]){
                min = arr[j];
                minidx = j;
            }
        }
        int temp = arr[minidx];
        arr[minidx] = arr[i];
        arr[i] = temp;
    }
}

// Through max value
static void selection2(int arr[]){
    for(int i=arr.length-1;i>=0;i--){
        int max = Integer.MIN_VALUE;
        int minidx = -1;
        for(int j=i;j>=0;j--){
            if(max < arr[j]){
                max = arr[j];
                minidx = j;
            }
        }
        int temp = arr[minidx];
        arr[minidx] = arr[i];
        arr[i] = temp;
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
        selection2(arr);
        System.out.println("Sorted array: ");
        for(int i: arr){
         System.out.print(i+ " ");
        }
        sc.close();
     }
    }
