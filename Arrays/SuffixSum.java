package Arrays;

import java.util.Arrays;

public class SuffixSum {
     public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int n = arr.length;

        int[] suffix = new int[arr.length];

        suffix[n-1] = arr[n-1];

        for(int i=n-2; i>=0; i--) {
            suffix[i] = suffix[i+1] + arr[i];
        }

        System.out.println("Prefix Sum:" + Arrays.toString(suffix));
    }
}
