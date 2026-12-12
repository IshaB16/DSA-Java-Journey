public class RadixSort {

    static int findMax(int[] arr){
        int max = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    static void countsort(int[] arr,int exp){
        int m = arr.length;
        int n = findMax(arr)+1;
        int[] output = new int[m];
        int[] count = new int[n];

        for(int i=0;i<m;i++){
            count[(arr[i]/exp)%10]++;
        }

        // prefix sum array of count array
        for(int i=1;i<n;i++){
            count[i] += count[i-1];
        }

        // Build the output array
        for(int i=m-1;i>=0;i--){
            int idx = count[(arr[i]/exp)%10]-1;
            output[idx] = arr[i];
            count[(arr[i]/exp)%10]--;
        }

        for(int i=0;i<m;i++){
            arr[i] = output[i];
        }

    }

    static void displayArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void radixsort(int[] arr){
        int max = findMax(arr);

        for(int exp=1;max/exp>0;exp*=10){
            countsort(arr,exp);
        }
    }


    public static void main(String[] args){
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("Before sorting: ");
        displayArr(arr);

        radixsort(arr);

        System.out.println("After sorting: ");
        displayArr(arr);
    }
    
}

// Time Complexity: O(d*(n+b)) where d is the number of digits in the maximum number, n is the number of elements in the input array, and b is the base of the numbering system (10 for decimal).
// Space Complexity : O(n+b)
// stable: Yes, it maintains the relative order of equal elements.
// in-place: No, it requires additional space for the output array and count array.