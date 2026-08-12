
public class TwoSum {

    // Method 1
        public static int[] twoSum(int[] nums, int target) {
            int ans[] = {-1};
           for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[j] == target - nums[i]){
                ans = new int[]{i , j};
                return ans;
                }
            }
           }
           return ans;
        }

        // Method 2
        static int[] twosumbyBS (int[] nums, int target){
            int[] arr = {-1};
            for(int i=0;i<nums.length;i++){
                int partner = target - nums[i];
                int low = i,high = nums.length-1;
                while (low <= high ) {
                    int mid = (low + high) / 2;
                    if(partner == nums[mid]){
                        arr = new int[]{i,mid};
                        return arr;
                    }
                    else if(partner > nums[mid]){
                        low = mid + 1;
                    }
                    else{
                        high = mid - 1;
                    }
                    
                }
            }
            return arr;
        }

        public static void main(String[] args) {
            int nums[] = {1,2,4,5,7,9,10};
            int target = 13;
           int arr[] = twosumbyBS(nums,target);
           for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
           }
        }
    
}
