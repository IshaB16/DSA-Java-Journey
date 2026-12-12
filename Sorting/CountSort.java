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

    static void countsort(int[] arr){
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
// Stable: No, it is not stable because the relative order of equal elements may not be preserved.
// Non-comparison based sorting algorithm