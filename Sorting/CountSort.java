package Sorting;
import java.util.Scanner;
public class CountSort {

    static void printarray(int arr[]){
        for(int i: arr){
            System.out.print(i+ " ");
           }
    }
 
    static int Findmax(int arr[]){
      int max = Integer.MIN_VALUE;
      for(int i=0;i<arr.length;i++){
        if(max < arr[i]){
            max = arr[i];
        }
      }
      return max;

    }

    // method 1
    static void basiccount(int arr[]){
        int max = Findmax(arr);
        int cnt[] = new int[max+1];
        for(int i=0;i<arr.length;i++){    // created frequency array
            cnt[arr[i]]++;
        }
        int k=0;
        for(int i=0;i<cnt.length;i++){   
          for(int j=0;j<cnt[i];j++){
            arr[k++] = i;
          }
        }
    }

    // method 2
    static void count(int arr[]){
      int n = arr.length;
      int output[] = new int[n];
      int max = Findmax(arr);
      int count[] = new int[max+1];
      for(int i=0;i<n;i++){   // frequency array
        count[arr[i]]++;
      }

      for(int i=1;i<count.length;i++){   // prefix sum of count array
        count[i] += count[i-1];
      }

      for(int i=n-1;i>=0;i--){  // taking element from original array and putting into output array in correct order
        int idx = count[arr[i]] - 1;
        output[idx] = arr[i];
        count[arr[i]]--;
    }

      for(int i=0;i<n;i++){    // putting element in original array by output array
        arr[i] = output[i];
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
        // basiccount(arr);
        count(arr);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }

    
}
