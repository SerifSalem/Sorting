package Scenario3;

import java.util.Arrays; // Used to print arrays easily

public class BubbleSort {
    // Method: performs improved bubble sort and tracks comparisons & swaps
    public static void bubbleSort(int[] myArray) {
        int firstPos = 0;                      // Start of unsorted section
        int lastPos = myArray.length - 1;      // End of unsorted section
        int lastSwapPos;                       // Tracks last swap position
        int temp;                              // Temporary variable for swapping
        int numComparisons = 0;                // Counter for comparisons
        int numSwaps = 0;                      // Counter for swaps

        // Continue until no unsorted section remains
        while (firstPos < lastPos) {
            lastSwapPos = firstPos; // Assume no swaps initially
            // Compare adjacent elements
            for (int i = firstPos; i < lastPos; i++) {
                numComparisons++; // Count each comparison
                // If current element is greater than next, swap them
                if (myArray[i] > myArray[i + 1]) {
                    numSwaps++; // Count each swap

                    // Perform swap
                    temp = myArray[i];
                    myArray[i] = myArray[i + 1];
                    myArray[i + 1] = temp;

                    lastSwapPos = i;        // Update last swap position

                }
            }

            // Reduce the sorting boundary
            // Everything after lastSwapPos is already sorted
            lastPos = lastSwapPos;
        }

        // Print performance results
        System.out.println("I made " + numComparisons + " comparisons and " + numSwaps + " swaps");
    }

    public static void main(String[] args) {

        // Test 1: Random order
        int[] arr1 = {5, 10, 9, 3, 54, 23, 1, 6, 32, 8};
        System.out.println("Random array (before): " + Arrays.toString(arr1));
        bubbleSort(arr1);
        System.out.println("Random array (after):  " + Arrays.toString(arr1));
        System.out.println();

        // Test 2: Already sorted
        int[] arr2 = {1, 3, 5, 6, 8, 9, 10, 23, 32, 54};
        System.out.println("Sorted array (before): " + Arrays.toString(arr2));
        bubbleSort(arr2);
        System.out.println("Sorted array (after):  " + Arrays.toString(arr2));
        System.out.println();

        // Test 3: Reverse order (worst case)
        int[] arr3 = {54, 32, 23, 10, 9, 8, 6, 5, 3, 1};
        System.out.println("Reverse array (before): " + Arrays.toString(arr3));
        bubbleSort(arr3);
        System.out.println("Reverse array (after):  " + Arrays.toString(arr3));
    }
}

