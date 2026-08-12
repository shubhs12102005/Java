package Binary_Search;

import java.util.Scanner;

public class First_And_Last_Occurance {
    
static int firstoccurance(int arr[],int target){
    int low = 0,high = arr.length-1;
    int fo = -1;
    while(low <= high){
        int mid = low + (high - low)/2;
       if(arr[mid] == target){
        fo = mid;
        high = mid - 1;
       }
       else if(target < arr[mid]){
        high = mid - 1;
       }
       else{
        low = mid + 1;
       }
    }
    return fo;
}

static int lastoccurance(int arr[],int target){
    int low = 0,high = arr.length-1;
    int lo = -1;
    while(low <= high){
        int mid = low + (high - low)/2;
       if(arr[mid] == target){
        lo = mid;
        low = mid + 1;
       }
       else if(target < arr[mid]){
        high = mid - 1;
       }
       else{
        low = mid + 1;
       }
    }
    return lo;
}

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.printf("Enter %d elements: ",n);
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter target element: ");
        int target = sc.nextInt();
        System.out.printf("%d firstly occures at %d index",target,firstoccurance(arr,target));
        System.out.println();
        System.out.printf("%d lastly occures at %d index",target,lastoccurance(arr,target));

        sc.close();

        }
    }

