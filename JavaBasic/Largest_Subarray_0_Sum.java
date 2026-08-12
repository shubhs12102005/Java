
import java.util.*;
class Largest_Subarray_0_Sum
{
    int maxLen(int arr[], int n)
    {
       HashMap<Integer, Integer> mp = new HashMap<>();
       int PrefSum = 0,MaxLength = 0;
       mp.put(0,-1);
       for(int i=0;i<arr.length;i++){
           PrefSum += arr[i];
           if(mp.containsKey(PrefSum)){
               MaxLength = Math.max(MaxLength,i - mp.get(PrefSum));
           } else{
           mp.put(PrefSum,i);
          }
       }
       return MaxLength;
    }
}