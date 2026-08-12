// In this we will print min value index in rotated sorted array
// (Ex, 1 2 3 4 5 -> 3 4 5 1 2) output will be 3rd index
package Binary_Search; 
public class RotatedSortedArray {
     
    static int findminidx(int arr[]){
        int n = arr.length;
        int st = 0,end = n-1;
        int ans = -1;
    while (st <= end) {
        int mid = st + (end - st)/2;
        if(arr[mid] <= arr[n-1]){
            ans = mid;
            end = mid - 1;
        }
        else{
            st = mid + 1;
        }
    }
    return ans;
    
    }
    
    public static void main(String[] args) {
        int arr[] = {3,4,5,1,2};
        System.out.printf("Min index: %d",findminidx(arr));
    }
}
