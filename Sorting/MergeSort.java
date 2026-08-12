package Sorting;
import java.util.Scanner;
public class MergeSort {

    static void printarray(int arr[]){
        for(int i: arr){
            System.out.print(i+ " ");
           }
    }

    static void merge(int arr[],int l,int mid,int r){
        int n1 = mid-l+1;      //subarrays length
        int n2 = r-mid;
        int left[] = new int[n1];   
        int right[] = new int[n2];
        int i,j,k;
        for(i=0;i<n1;i++) left[i] = arr[l+i];       //putting sorted half 2 arrays into subarray
        for(j=0;j<n2;j++) right[j] = arr[mid+1+j];
        i = 0;
        j = 0;
        k = l;
        while(i<n1 && j<n2){                         
            if(left[i] < right[j]){            //comparing subarrays and putting into main array 
                arr[k++] = left[i++];

            }
            else
               arr[k++] = right[j++];
        }
        while(i < n1){
            arr[k++] = left[i++];
        }
        while(j < n2){
            arr[k++] = right[j++];
        }
}
    
    static void mergesort(int arr[],int l,int r){
        if(l >= r) return;
        int mid = (l+r)/2;
        mergesort(arr, 0, mid);
        mergesort(arr, mid+1, r);
        merge(arr,l,mid,r);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
         arr[i] = sc.nextInt();
        } 
        mergesort(arr,0,arr.length-1);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }
}
