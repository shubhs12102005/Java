package Arrays;

public class SlidingWindow {

    // This approach is not efficient because it is finding the sum at every window
    // in nested loop which takes o(n2) TC
    public static int bruteforce(int arr[], int k) {
        int max = 0;

        for (int i = 0; i < arr.length - k; i++) {
            int tempMax = 0;
            for (int w = i; w < i + k; w++) {
                tempMax += arr[w];
            }

            max = Math.max(max, tempMax);
        }
        return max;
    }

    // It dont create new window at every element, it just adds new element and remove older element
    // It take o(n-k) TC
    public static int optimized(int arr[], int k) {
        int max = 0;
        int tempMax = 0;

        for (int i = 0; i < k; i++) {
           tempMax += arr[i];  
        }
        max = tempMax;

        for(int i=k; i<arr.length; i++) {
            tempMax = tempMax + arr[i] - arr[i-k]; // It means remove older ele and add new one
            max = Math.max(max, tempMax);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        System.out.println("Brute force Approach " + bruteforce(arr, k));
        System.out.println("Optimized Approach " + optimized(arr, k));
    }
}
