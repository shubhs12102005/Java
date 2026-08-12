package Sorting;
import java.util.*;
public class BucketSort {

    static void printarray(float arr[]){
        for(float i: arr){
            System.out.print(i+ " ");
           }
    }

    static void bucket(float arr[]){
        int n = arr.length;
        ArrayList<Float>[] bucket = new ArrayList[n];  
        // creating a bucket
        for(int i=0;i<n;i++){              
            bucket[i] = new ArrayList<>();
        }
         
        // adding an element in bucket
        for(int i=0;i<n;i++){ 
            int bucketindex = (int) arr[i] * n;
            bucket[bucketindex].add(arr[i]);
        }
         
        // Sort the buckets
        for(int i=0;i<bucket.length;i++){
           Collections.sort(bucket[i]);
        }

        // Merge all buckets to get final sorted array
        int idx = 0;
        for(int i=0;i<bucket.length;i++){
            ArrayList<Float> currbucket = bucket[i];
            for(int j=0;j<currbucket.size();j++){
                arr[idx++] = currbucket.get(j);
            } 

        }
    }

public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        float arr[] = new float[n];
        for(int i=0;i<n;i++){
         arr[i] = sc.nextInt();
        } 
        bucket(arr);
        System.out.println("Sorted array: ");
        printarray(arr);
       
        sc.close();
     }
    
}