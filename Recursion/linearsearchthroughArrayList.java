package Recursion;
import java.util.ArrayList;
import java.util.Scanner;

public class linearsearchthroughArrayList {
    
  
   static ArrayList<Integer> Allindex(int arr[],int idx,int target){
      ArrayList<Integer> ans = new ArrayList<>();
      if(idx >= arr.length){
        return ans;
      }
      if(arr[idx] == target){  // 1st index it wil give
        ans.add(idx);
      }
      ArrayList<Integer> smallans = Allindex(arr, idx+1, target);  // another all it will give 
       ans.addAll(smallans);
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
    // ArrayList<Integer> ans = Allindex(arr,0,target);
    System.out.println(Allindex(arr, 0, target));
    sc.close();
}


}
