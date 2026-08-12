package Recursion;
import java.util.Scanner;

public class linearSearch {
  static int last = 0;

    static Boolean linear(int arr[],int idx,int target){
        if(idx >= arr.length){
            return false;
        }
        if(arr[idx] == target){
            return true;
      }
         return linear(arr, idx+1, target);
        // if(linear(arr, idx+1, target)){
        //     return true;
        // }else{
        //     return false;
        // }

  } 
  static int index(int arr[],int idx,int target){
    if(idx >= arr.length){
        return -1;
    }
    if(arr[idx] == target){
        return idx;
  }
     int ans = index(arr, idx+1, target);
     return ans;
}

static void allindex(int arr[],int idx,int target){
    if(idx >= arr.length){
        return;
    }
    if(arr[idx] == target){
        System.out.print(idx+ " ");
    }
      allindex(arr, idx+1, target);

}

 static int lastindex(int arr[],int idx,int target){
    if(idx >= arr.length){
        return -1;
    }
    if(arr[idx] == target){
        last = idx;
    }
    int ans = lastindex(arr, idx+1, target);
    return ans;
    
}
    public static void main(String[] args) {  
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = sc.nextInt();
    System.out.print("Enter "+n+" numbers : ");
    int arr[] = new int[n];
    for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
    }
    System.out.print("Enter target element: ");
    int target = sc.nextInt();
        // if((linear(arr, 0, target)){
        //     sout("YES.");
        // }else{
        //     sout("NO.");
        // }
        // System.out.println(linear(arr, 0, target));   // it tells target element is present or not
        // System.out.println(index(arr, 0, target));    // its tells 1st index of the target element
        // allindex(arr, 0, target);                     // it tells all the index of target element
        System.out.println(lastindex(arr,0,target)); // it gives last index of target element
        sc.close();


}

}
