public class MergeSort {
    static void mergesort(int[] arr,int l,int r){
        int mid = (l+r)/2;
        
        if(l>=r){
            return;
        }

        mergesort(arr,l,mid);
        mergesort(arr,mid+1,r);
        merge(arr,l,mid,r);
    }

    static void merge(int[] arr,int l,int mid,int r){
        int n1 = mid-l+1;
        int n2 = r-mid;

        int[] left = new int[n1];
        int[] right = new int[n2];
        int i,j,k;

        for(i=0;i<n1;i++){
            left[i] = arr[l+i];
        }

        for(j=0;j<n2;j++){
            right[j] = arr[mid+1+j];
        }

        i=0;
        j=0;
        k=l;

        while(i<n1 && j<n2){
            if(left[i] <= right[j]){
                arr[k] = left[i];
                k++;
                i++;
            }
            else{
                arr[k] = right[j];
                k++;
                j++;
            }
        }

        while(i<n1){
            arr[k] = left[i];
            k++;
            i++;
        }

        while(j<n2){
            arr[k] = right[j];
            k++;
            j++;
        }
    }

    static void displayArr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    }

    public static void main(String[] args){
        int[] arr = {7,20,90,11,8,2};
        int n = arr.length;
        System.out.println("Unsorted Array : ");
        displayArr(arr);

        mergesort(arr,0,n-1);

        System.out.println("Sorted Array : ");
        displayArr(arr);
    } 
}

// Time Complexity
// Best Case : O(nlogn)
// Average Case : O(nlogn)  
// Worst Case : O(nlogn)
// Space Complexity : O(n)
// NOT IN-PLACE SORTING ALGORITHM
// stability : Stable Sorting Algorithm