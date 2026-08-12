public class Misiising_Number {

    static int misssing(int[] arr){
        int n = arr.length+1;
        int exp_sum = n * (n+1) / 2;
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }
        return exp_sum - sum;
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6};
        System.out.println(misssing(arr));
    }
}
