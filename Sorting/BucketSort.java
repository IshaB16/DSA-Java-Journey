import java.util.ArrayList;
import java.util.Collections;
public class BucketSort {
    
    static void bucketsort(float[] arr){
        // Buckets
        int n = arr.length;
        ArrayList<Float>[] buckets = new ArrayList[n];

        //  create empty buckets
        for(int i=0;i< n;i++){
            buckets[i] = new ArrayList<Float>();
        }

        // add elements into our buckets
        for(int i=0;i<n;i++){
            int bucketIndex = (int) arr[i] * n;
            buckets[bucketIndex].add(arr[i]);
        }

        //sort each bucket individually
        for(int i=0;i< buckets.length;i++){
            Collections.sort(buckets[i]);
        }

        // merge all buckets to get final sorted array
        int index = 0;
        for(int i=0;i<buckets.length;i++){
            ArrayList<Float> currBucket = buckets[i];
            for(int j=0;j<currBucket.size();j++){
                arr[index++] = currBucket.get(j);
            }
        }
    }

    static void displayArr(float[] arr){
        for(float f : arr){
            System.out.print(f + " ");
        }
    }

    public static void main(String[] args){
        float[] arr = {0.42f,0.32f,0.25f,0.52f,0.23f,0.47f,0.51f,0.92f,0.68f,0.75f};

        System.out.println("Before sorting: ");
        displayArr(arr);

        System.out.println();

        bucketsort(arr);

        System.out.println("After sorting: ");
        displayArr(arr);
    }
}

// Time Complexity: O(n+k) where n is the number of elements in the input array and k is the number of buckets.
// Space Complexity: O(n+k) where n is the number of elements in the input array and k is the number of buckets.
// In-place algorithm: No, it requires additional space for the buckets.
// Stable: Yes, it maintains the relative order of equal elements.