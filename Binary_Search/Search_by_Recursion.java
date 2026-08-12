package Binary_Search;

import java.util.Scanner;

public class Search_by_Recursion {
    
static boolean search(int arr[],int target,int low,int high){
    if(low > high){
        return false;
    }
    int mid = (low + high)/2;
    if(arr[mid] == target) return true;
    else if(target > arr[mid])
    return search(arr, target, mid+1, high);
    else
    return search(arr, target, low, mid-1);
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
        System.out.print(search(arr,target,0,n-1));
        sc.close();

        }
    }


