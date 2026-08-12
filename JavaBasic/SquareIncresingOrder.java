public class SquareIncresingOrder {

    static void printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    
    //1st we will sort the array (in-place)
    static void sort(int arr[]){
        for(int i=0;i<arr.length;i++){
            if(i <= arr.length-2 && arr[i] > arr[i+1]){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
    }

    //2nd we will put square into array
    static void square(int arr[]){
        for(int i=0;i<arr.length;i++){
            arr[i] = arr[i] * arr[i];
        }
    }
    public static void main(String[] args) {
        int arr[] = {10,3,4,5,8};
        sort(arr);
        printarray(arr);
        square(arr);
        printarray(arr);
    }
}
