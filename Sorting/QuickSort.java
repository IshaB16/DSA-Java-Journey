public class QuickSort {

    static void quicksort(int[] arr, int st, int end){
        if(st>=end){
            return;
        }

        int pi = partition(arr,st,end);

        quicksort(arr,st,pi-1);

        quicksort(arr,pi+1,end);
    }

    static int partition(int[] arr, int st,int end){
        int pivot = arr[st];

        int count = 0;
        for(int i=st+1;i<=end;i++){
            if(arr[i] < pivot){
                count++;
            }
        }

        int pivotIndex = st + count;
        swap(arr,st,pivotIndex);

        int i = st;
        int j = end;

        while(i<pivotIndex && j>pivotIndex){
            while(arr[i] < pivot){
                i++;
            }

            while(arr[j] > pivot){
                j--;
            }

            if(i<pivotIndex && j>pivotIndex){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
 
        return pivotIndex;
    }

    static void displayArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void swap(int[] arr,int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    public static void main(String[] args){
        int[] arr = {5,13,8,7,10,2,4};

        System.out.println("Array before sorting:");
        displayArr(arr);

        quicksort(arr,0,arr.length-1);

        System.out.println("Array after sorting:");
        displayArr(arr);
    }
}

// Time Complexity : O(nlogn) in average case and O(n^2) in worst case
// Best Case : O(nlogn)
// Space Complexity : O(logn) in average case and O(n) in worst case
// Stability : Not Stable
// in-place : Yes