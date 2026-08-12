package Sorting;
import java.util.Scanner;
public class Oneswap {

    static void printarray(int arr[]){
        for(int i: arr){
            System.out.print(i+ " ");
           }
    }

    static void sort(int arr[]){
        int n = arr.length;
        int x = -1;
        int y = -1;
        if(n <= 1){
            return;
        }

        for(int i=1;i<n;i++){      // only 1 swap we want to do 
            if(arr[i-1]> arr[i]){
                if(x == -1){     // 1st conflict
                   x = i-1;
                   y = i;
                }
                else{           // 2nd conflict 
                    y = i;
                }
            }
        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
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
