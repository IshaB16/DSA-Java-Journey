public class CountSort {

    static int findMax(int[] arr){
        int max = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        return max;
    }

    static void basicCountsort(int[] arr){
        //find th largest element in the array
        int max = findMax(arr);

        int n = max+1;
        int[] count = new int[n];

        for(int i=0;i<arr.length;i++){
            count[arr[i]]++; 
        }

        int k=0;
        for(int i=0;i<count.length;i++){
            while(count[i] > 0){
                arr[k] = i;
                k++;
                count[i]--;
            }
        }
    }

    static void displayArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void countsort(int[] arr){
        int m = arr.length;
        int n = findMax(arr)+1;
        int[] output = new int[m];
        int[] count = new int[n];

        for(int i=0;i<m;i++){
            count[arr[i]]++;
        }

        // prefix sum array of count array
        for(int i=1;i<n;i++){
            count[i] += count[i-1];
        }

        // Build the output array
        for(int i=m-1;i>=0;i--){
            int idx = count[arr[i]]-1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }

        // Copy the output array to the original array
        for(int i=0;i<m;i++){
            arr[i] = output[i];
        }
    }

    public static void main(String[] args){
        int[] arr = {4,3,1,5,3,1,3,5};

        System.out.println("Before sorting: ");
        displayArr(arr);

        countsort(arr);

        System.out.println("After sorting: ");
        displayArr(arr);
    }
}

// Time Complexity: O(n+k) where n is the number of elements in the input array and k is the range of the input.
// Space Complexity: O(k) where k is the range of the input.
//  In place algorithm: No, it requires additional space for the count array.
// Stable: Yes, it maintains the relative order of equal elements.
// Non-comparison based sorting algorithm