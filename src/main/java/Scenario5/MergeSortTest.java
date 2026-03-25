package Scenario5;
import java.util.Arrays;

public class MergeSortTest {
    public static void main(String[] args) {
        System.out.println("=== Testing MergeSort on 10-element arrays ===");
        // (i) Random order
        // Array contains values in no particular order
        int[] arr1 = {5, 9, 2, 10, 1, 7, 6, 4, 3, 8};
        System.out.println("\nRandom order (before):  " + Arrays.toString(arr1));
        MergeSort.mergeSort(arr1);
        System.out.println("Random order (after):   " + Arrays.toString(arr1));

        // (ii) Already sorted
        // Best-case scenario: array is already in ascending order
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("\nSorted order (before): " + Arrays.toString(arr2));
        MergeSort.mergeSort(arr2);
        System.out.println("Sorted order (after):  " + Arrays.toString(arr2));

        // (iii) Reverse order
        // Worst-case scenario: array is completely reversed
        int[] arr3 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        System.out.println("\nReverse order (before): " + Arrays.toString(arr3));
        MergeSort.mergeSort(arr3);
        System.out.println("Reverse order (after):  " + Arrays.toString(arr3));
    }
}

