public class SelectionSort {

    static void selection(int[] arr) {
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int min_index = i;

            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args){

        int[] arr = {5,3,2,1,4};

        selection(arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

    }
    
}

// Time Complexity
// Best Case : O(n^2)
// Average Case : O(n^2)
// Worst Case : O(n^2)
// Space Complexity : O(1)
// IN-PLACE SORTING ALGORITHM
// Not a Stable Sorting Algorithm