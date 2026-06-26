package DivideAndConquerPractice;

public class QuickSort {
	   public static void printArr(int arr[]) {
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println();
	    }

	    public static void quickSort(int arr[], int si, int ei) {
	        if (si >= ei) {
	            return;
	        }

	        int pIdx = partition(arr, si, ei);

	        quickSort(arr, si, pIdx - 1); // left
	        quickSort(arr, pIdx + 1, ei); // right
	    }

	    public static int partition(int arr[], int si, int ei) {
	        int pivot = arr[ei];
	        int i = si - 1;

	        for (int j = si; j < ei; j++) {   // ✅ start from si
	            if (arr[j] <= pivot) {
	                i++;

	                // ✅ correct swap
	                int temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;
	            }
	        }

	        // ✅ correct pivot placement
	        i++;
	        int temp = arr[i];
	        arr[i] = arr[ei];
	        arr[ei] = temp;

	        return i;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int arr[] = {6, 3, 9, 8, 2, 5};

	        quickSort(arr, 0, arr.length - 1);
	        printArr(arr);

	}

}
