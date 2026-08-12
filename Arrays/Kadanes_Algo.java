package Arrays;

public class Kadanes_Algo {

    // This approach is not efficient because in nested loop which takes o(n2) TC
    public static int bruteforce(int arr[]) {
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            int tempMax = 0;
            for (int j = i; j < arr.length; j++) {
                tempMax += arr[j];
                max = Math.max(max, tempMax);
            }

        }
        return max;
    }

    
    // By Kadane's algorithm, if tempMax going in negative means it can't be maximum sum of an array ,It takes o(n) TC
    public static int Kadanes_algo(int arr[]) {
        int max = 0;
        int tempMax = 0;

        for (int i = 0; i < arr.length; i++) {
            tempMax += arr[i];
            max = Math.max(max, tempMax);

            if(tempMax < 0) {
                tempMax = 0;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = { 3, -4, 5, 4, -1, 7, -8 };

        System.out.println("Brute force Approach " + bruteforce(arr));
        System.out.println("Optimized Approach " + Kadanes_algo(arr));
    }
}
