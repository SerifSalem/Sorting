package Scenario5;

public class MergeSort {
    // Public method to start merge sort
    public static void mergeSort(int[] array) {
        // If array has 0 or 1 element, it is already sorted
        if (array.length < 2) {return;}
        mergeSort(array, 0, array.length - 1);        // Call recursive method
    }

    // Recursive method: splits the array into smaller parts
    private static void mergeSort(int[] array, int left, int right) {
        if (left >= right) {return;}            // Base case: one element
        int mid = (left + right) / 2;
        mergeSort(array, left, mid);        // Sort left half
        mergeSort(array, mid + 1, right);        // Sort right half
        merge(array, left, mid, right);        // Merge both halves
    }

    // Merge method: combines two sorted halves
    private static void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] leftArray = new int[n1];        // Temporary arrays
        int[] rightArray = new int[n2];        // Temporary arrays
        // Copy data into temp arrays
        for (int i = 0; i < n1; i++) {leftArray[i] = array[left + i];}
        for (int j = 0; j < n2; j++) {rightArray[j] = array[mid + 1 + j];}
        int i = 0, j = 0, k = left;

        // Merge the temp arrays back into original array
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {array[k] = leftArray[i];i++;}
            else {array[k] = rightArray[j]; j++;}
            k++;
        }

        // Copy remaining elements (if any)
        while (i < n1) {array[k] = leftArray[i]; i++; k++;}
        while (j < n2) {array[k] = rightArray[j]; j++; k++;}
    }
}
