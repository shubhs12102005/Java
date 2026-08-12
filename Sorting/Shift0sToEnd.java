package Sorting;

import java.util.Scanner;

public class Shift0sToEnd {

    // Through Bubble Sort because we dont want to change order of numbers
    static void shift(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j] == 0 && arr[j+1] != 0){
                   int temp = arr[j];
                   arr[j] = arr[j+1];
                   arr[j+1] = temp;
                }
            }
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
        shift(arr);
        System.out.println("Sorted array: ");
        for(int i: arr){
         System.out.print(i+ " ");
        }
        sc.close();
     }

}
