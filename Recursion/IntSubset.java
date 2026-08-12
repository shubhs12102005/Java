package Recursion;
import java.util.Scanner;

class IntSubset{

static void subset(int arr[],int idx,int sum){
    if(idx >= arr.length){
        System.out.print(sum+" ");
        return;
    }
    subset(arr,idx+1,sum);
    subset(arr, idx+1, sum+arr[idx]);
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        subset(arr,0,0);
        sc.close();
    }
}