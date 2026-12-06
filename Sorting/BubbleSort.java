public class BubbleSort {

    static void bubblesort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag = false; // if any swap happens, set flag to true
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true; // swap happened
                }
            }
            if(flag == false) {
                return; // no swap happened, array is sorted
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4,7,3,2,6,9};
        bubblesort(arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}

// Time Complexity
// Best Case : O(n)
// Average Case : O(n^2)
// Worst Case : O(n^2)
// Space Complexity : O(1)
// IN-PLACE SORTING ALGORITHM
// Stable Sorting Algorithm