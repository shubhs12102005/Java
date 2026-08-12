package Sorting;
import java.util.Scanner;
public class QuickSort {

    static void printarray(int arr[]){
        for(int i: arr){
            System.out.print(i+ " ");
           }
    }

    static void swap(int arr[],int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    // static int partition(int arr[],int st,int end){
    //     int pivot = arr[st];
    //     int count = 0;
    //     for(int i=st+1;i<=end;i++){
    //         if(arr[i] <= pivot) count++;
    //     }
    //     int pivotindex = st+count;
    //     swap(arr, st, pivotindex);
    //     int i=st,j=end;
    //     while(i<pivotindex && j>pivotindex){
    //         while (arr[i] <= pivotindex) i++;
    //         while(arr[j] > pivotindex) j--;
    //         if(i<pivotindex && j>pivotindex){
    //             swap(arr, i, j);
    //             i++;
    //             j--;
    //         }
    //     }
    //     return pivotindex;

    // }

    static int partition2(int arr[],int st,int end){
    int pivot = arr[st];
    int i=st+1;
    int j=end;

    do {
        while (arr[i] <= pivot) {
            i++;
        }
        while (arr[j] > pivot) {
            j--;
        }
        if(i<j){
            swap(arr, i, j);
        }
    } while (i<j);
    swap(arr, st, j);
    return j;
    
    }


    static void quick(int arr[],int st,int end){
        if(st < end) {
        int pi = partition2(arr,st,end);
        quick(arr, st, pi-1);
        quick(arr, pi+1, end);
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
        quick(arr,0,n-1);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }
    
}