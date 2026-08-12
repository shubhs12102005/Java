package Sorting;

import java.util.Scanner;

public class SortNegariveAndPositive {
 
    static void printarray(int arr[]){
        for(int i: arr){
            System.out.print(i+ " ");
           }
    }

    static void sort(int arr[]){
        int st = 0,ls = arr.length-1;
        while (st < ls) {
            while (arr[st] < 0) st++;
            while (arr[ls] >= 0 ) ls--;
            if(st < ls){
                int temp = arr[st];
                arr[st] = arr[ls];
                arr[ls] = temp;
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
        sort(arr);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }

    

}
