package Sorting;
import java.util.Scanner;
public class InsertionSort {

    //  method 1
    static void insertion(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=1;j<=arr.length-1;j++){
                if(arr[j] < arr[j-1]){
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
//   method 2
    static void insertion2(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int j=1;
            if(arr[j] >=1 && arr[j] < arr[j-1]){
               int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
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
        insertion(arr);
        System.out.println("Sorted array: ");
        for(int i: arr){
         System.out.print(i+ " ");
        }
        sc.close();
     }

}
