package Binary_Search;
import java.util.Scanner;
public class Simple {

    static boolean search(int arr[],int target){
        int low = 0,high = arr.length-1;
        while(low <= high){
            int mid = (low + high)/2;
            if(arr[mid] == target){
                return true;
            }
            else if(target > arr[mid]){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return false;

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
        int target = 0;
        while(target != 10){
        System.out.printf("%d is exist: %b",target,search(arr,target));
        target++;
        System.out.println();
        }
        sc.close();
    }
}
