package Scenario4;

import java.util.Random;

public class BubbleSortTiming {
    // Optimised Bubble Sort (no printing, no counters → for accurate timing)
    public static void bubbleSort(int[] arr) {

        int lastPos = arr.length - 1;
        int lastSwapPos;
        int temp;

        // Continue while unsorted section exists
        while (lastPos > 0) {
            lastSwapPos = 0; // Track last swap
            for (int i = 0; i < lastPos; i++) {
                // Compare adjacent elements
                if (arr[i] > arr[i + 1]) {
                    // Swap elements
                    temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    // Record position of last swap
                    lastSwapPos = i;
                }
            }
            // Reduce boundary to last swap position
            lastPos = lastSwapPos;
        }
    }

    // Helper method: generates random array of given size
    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        // Fill array with random integers
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10000);
        }
        return arr;
    }

    public static void main(String[] args) {
        // Array sizes to test (doubling each time)
        int[] sizes = {100, 200, 400, 800, 1600, 3200, 6400};
        // Loop through each size
        for (int size : sizes) {
            long totalTime = 0; // Store total execution time for 1000 runs
            // Perform 1000 timed sorts
            for (int i = 0; i < 1000; i++) {
                int[] arr = generateRandomArray(size);
                long startTime = System.nanoTime(); // Start timing
                bubbleSort(arr);
                long endTime = System.nanoTime(); // End timing
                totalTime += (endTime - startTime);
            }

            // Convert nanoseconds to milliseconds for readability
            double timeInMs = totalTime / 1_000_000.0;
            // Output result as (size, time)
            System.out.println("Size: " + size + " → Total Time (1000 runs): " + timeInMs + " ms");
        }
    }
}
