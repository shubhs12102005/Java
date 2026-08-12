package Binary_Search;
public class DistrubuteChcolate {

    static boolean isDistributionPossible(int arr[],int m,int mxChocolate){
        int NoOfStudent = 1 ;
        int choc = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] > mxChocolate) return false;
            if(choc + arr[i] <= mxChocolate){
                choc += arr[i];
            }
            else{
                NoOfStudent++;
                choc = arr[i];
            }
        }
        // if(NoOfStudent > m) return false;
        // return true;
        return NoOfStudent <= m;
    }

    static int Distribute(int arr[],int m){
        if(arr.length < m) return -1;
       int ans = 0,st = 1,end = (int) 1e9;
       while(st <= end){
        int mid = st + (end-st)/2;
        if(isDistributionPossible(arr,m,mid)){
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
        int arr[] = {5,3,1,4,2};
        int m = 3;
        System.out.println(Distribute(arr,m));
    }

    
}