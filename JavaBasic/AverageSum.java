public class AverageSum {

    static double average(int[] arr){
        int sum = 0,count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] > 0){
                sum += arr[i];
                count++;
            }
        }
        double ave = (double)sum / count;
        return ave;
        }
    public static void main(String[] args) {
        int arr[] = {-3, -2, 0, -7, 25, 12, -11};
        System.out.println(average(arr));
    }
}
