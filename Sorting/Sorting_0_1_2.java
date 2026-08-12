package Sorting;
import java.util.Scanner;
class Sorting_0_1_2{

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

    // method 1
    static void sort(int arr[]){
    int count_0 = 0,count_1 = 0,count_2 = 0;
    for(int i: arr){
        if(i == 0){
            count_0++;
        }
        else if(i == 1){
            count_1++;
        }
        else{
            count_2++;
        }
    }
     int k = 0;
    while(count_0 > 0){
      arr[k++] = 0;
      count_0--;
    }
    while(count_1 > 0){
        arr[k++] = 1;
        count_1--;
      }
      while(count_2 > 0){
        arr[k++] = 2;
        count_2--;  
    }

    }

    // method 2
    static void sort2(int arr[]){
        int low = 0;int mid = 0;int high = arr.length-1;
        while(mid <= high){
            if(arr[mid] == 0){
                swap(arr,low,mid);
                mid++;
                low++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else{
                swap(arr,mid,high);
                high--;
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
        // sort(arr);
        sort2(arr);

        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }


}