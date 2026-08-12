package Binary_Search;

public class SearchInDuplicatEle {
    
    static boolean find(int arr[],int target){
        int st = 0,end = arr.length-1;
        while(st <= end){
          int mid = st + (end - st)/2;
          if(arr[mid] == target){
              return true;
          }
          if(arr[st] == arr[mid] && arr[end] == arr[mid]){  // checking start mid and end are equal or not
            st++;
            end--;
          }
           else if(arr[mid] <= arr[end]){
              if(target > arr[mid] && target <= arr[end]){
                  st = mid + 1;
              }
              else{
                  end = mid - 1;
              }
          }
              else{
                  if(target >= arr[st] && target < arr[mid]){
                      end = mid - 1;
                  }
                  else{
                      st = mid + 1;
                  }
  
          }
        }
        return false;
      }
      
      public static void main(String[] args) {
          int arr[] = {3,4,5,1,2};
          int target = 2;
          System.out.println(find(arr,target));
      }
  
}
