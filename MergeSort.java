package DivideAndConquerPractice;

public class MergeSort {
	 public static void printArr(int arr[]) {
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println();
	    }

	    public static void mergeSort(int arr[], int si, int ei) {
	        if (si >= ei) {
	            return;
	        }

	        int mid = si + (ei - si) / 2;

	        // left part
	        mergeSort(arr, si, mid);

	        // right part
	        mergeSort(arr, mid + 1, ei);

	        // merge
	        merge(arr, si, mid, ei);
	    }

	    public static void merge(int arr[], int si, int mid, int ei) {
	        int temp[] = new int[ei - si + 1];

	        int i = si;       // left iterator
	        int j = mid + 1;  // right iterator
	        int k = 0;        // temp array iterator

	        // compare elements
	        while (i <= mid && j <= ei) {
	            if (arr[i] < arr[j]) {
	                temp[k] = arr[i];
	                i++;
	            } else {
	                temp[k] = arr[j];
	                j++;
	            }
	            k++;
	        }

	        // left part remaining
	        while (i <= mid) {
	            temp[k++] = arr[i++];
	        }

	        // right part remaining
	        while (j <= ei) {
	            temp[k++] = arr[j++];
	        }

	        // copy temp to original array
	        for (k = 0, i = si; k < temp.length; k++, i++) {
	            arr[i] = temp[k];
	        }
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[] = {6, 3, 9, 5, 2, 8};

	        mergeSort(arr, 0, arr.length - 1);
	        printArr(arr);

	}

}
