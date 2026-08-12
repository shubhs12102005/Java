package Arrays;
import java.util.Arrays;

public class Deletion {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5, 6 };
        int pos = 3; // idx

        // New array to remove element
        int[] newArr = new int[arr.length - 1];
        int idx = 0;

        // if pos == i then remove it and add all other that ele
        for (int i = 0; i < arr.length; i++) {
            if (i == pos)
                continue;
            newArr[idx++] = arr[i];
        }
      
        System.out.println("After Deletion"+Arrays.toString(newArr));
    }
}
