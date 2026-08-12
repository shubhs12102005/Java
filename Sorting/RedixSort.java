package Sorting;
import java.util.Scanner;
class RedixSort {
    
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

      static void count(int arr[],int place){
        int n = arr.length;
        int output[] = new int[n];
        int count[] = new int[10];
        for(int i=0;i<n;i++){               // Ceate frequency array for that digit
            count[(arr[i]/place) % 10]++;
        }

        for(int i=1;i<count.length;i++){    // Crete prefix sum
            count[i] += count[i-1];
        }

        for(int i=n-1;i>=0;i--){   // We taking elements from original array and putting in proper order in output array
            int idx = count[(arr[i]/place) % 10] - 1;
            output[idx] = arr[i];
            count[(arr[i]/place) % 10]--;
        }

        for(int i=0;i<n;i++){
            arr[i] = output[i];
        }
      }
    
      static void redix(int arr[]){
        int max = Findmax(arr);
        for(int place =1;max/place > 0;place*=10){
            count(arr,place);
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
        redix(arr);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }

    
}
