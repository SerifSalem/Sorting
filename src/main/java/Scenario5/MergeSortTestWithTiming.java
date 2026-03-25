package Scenario5;

import java.util.Arrays;

public class MergeSortTestWithTiming {

    // Helper method to measure time
    public static void testWithTime(int[] arr, String label) {

        System.out.println("\n" + label + " (before): " + Arrays.toString(arr));

        long startTime = System.nanoTime(); // start timing

        MergeSort.mergeSort(arr);

        long endTime = System.nanoTime();   // end timing

        System.out.println(label + " (after):  " + Arrays.toString(arr));

        // Calculate time taken
        long duration = endTime - startTime;

        System.out.println("Time taken: " + duration + " ns");
    }

    public static void main(String[] args) {

        System.out.println("=== Testing MergeSort on 10-element arrays ===");

        // (i) Random order
        int[] arr1 = {5, 9, 2, 10, 1, 7, 6, 4, 3, 8};
        testWithTime(arr1, "Random order");

        // (ii) Already sorted
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        testWithTime(arr2, "Sorted order");

        // (iii) Reverse order
        int[] arr3 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        testWithTime(arr3, "Reverse order");
    }
}
