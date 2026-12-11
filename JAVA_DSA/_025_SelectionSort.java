package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * SELECTION SORT ALGORITHM: MAX-PLACEMENT & MIN-PLACEMENT APPROACHES
 * ============================================================================
 * 1. Core Idea: Divide the array into a sorted portion and an unsorted portion.
 *    In each pass 'i', find the maximum element in the remaining unsorted prefix
 *    [0 .. arr.length - i - 1] and swap it into its final sorted index 'last'.
 * 2. Why At Most O(N) Swaps: Unlike Bubble Sort (which performs up to O(N^2)
 *    swaps), Selection Sort performs at most N swaps total—making it useful when
 *    memory writes/swaps are expensive or on small lists.
 * 3. Unstable Sorting Algorithm: Long-distance swaps can jump equal elements
 *    past each other (e.g., [5a, 5b, 2] -> swapping 5a with 2 produces [2, 5b, 5a],
 *    reversing the original relative order of 5a and 5b).
 * 4. Time & Space Complexity:
 *    - Best Case Time  : O(N^2) — always scans the remaining unsorted portion.
 *    - Worst Case Time : O(N^2) — ~N(N - 1)/2 comparisons regardless of order.
 *    - Auxiliary Space : O(1)   — sorts in-place without extra memory.
 * ============================================================================
 */
public class _025_SelectionSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. SELECTION SORT BY PLACING MAXIMUM AT THE END (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Selection Sort (Max-to-End) Output ---");
        int[] arr = {4, 3, 5, 1, 2};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        selection(arr);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. SELECTION SORT BY PLACING MINIMUM AT THE START (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Selection Sort (Min-to-Start Counterpart) Output ---");
        int[] arr2 = {4, 3, 5, 1, 2};
        selectionByMin(arr2);
        System.out.println("After sorting:  " + Arrays.toString(arr2));
    }

    // ------------------------------------------------------------------------
    // A. SELECTION SORT (FIND MAX IN [0..last] AND SWAP WITH 'last')
    // ------------------------------------------------------------------------
    static void selection(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            // Find the max item in the remaining array and swap with correct index
            int last = arr.length - i - 1;
            int max = getMaxIndex(arr, 0, last);
            swap(arr, max, last);
        }
    }

    // ------------------------------------------------------------------------
    // B. HELPER: FIND INDEX OF MAXIMUM ELEMENT IN INCLUSIVE RANGE [start, end]
    // ------------------------------------------------------------------------
    static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }

        return max;
    }

    // ------------------------------------------------------------------------
    // C. HELPER: SWAP TWO ELEMENTS IN-PLACE BY INDEX
    // ------------------------------------------------------------------------
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    // ------------------------------------------------------------------------
    // D. COUNTERPART APPROACH: SELECTION SORT BY PLACING MINIMUM AT FRONT
    // ------------------------------------------------------------------------
    // Classic textbook variant: finds the smallest element in [i .. length - 1]
    // and swaps it into index 'i' from left to right.
    static void selectionByMin(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            swap(arr, i, minIndex);
        }
    }
}

/*
 * ============================================================================
 * PERSONAL SELECTION SORT NOTES (PRESERVED):
 * ============================================================================
 * Selection sort:
 *     - Select the element and put it on correct position/index
 * TC: Worst case - O(N^2)
 *     Best case  - O(N^2)
 *
 *     // Performs well in small list
 *
 * Stability: Unstable algorithm
 *
 * i.e. Select the largest element and put it at last index, then select second
 * largest and put it at second-to-last index, and so on till all the array ->
 * no need to check the already-sorted suffix at the end.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Inclusive Upper Bound ('i <= end') in getMaxIndex(arr, 0, last):
 *    Because 'last = arr.length - i - 1' is a valid array index (not length),
 *    getMaxIndex MUST use 'i <= end' (inclusive). Using 'i < end' ignores 'arr[last]'
 *    and fails whenever the largest element is already sitting at 'last'!
 *
 * 2. No Early-Exit Optimization Unlike Bubble Sort:
 *    Even if the input array is already sorted ({1, 2, 3, 4, 5}), Selection Sort
 *    still scans the entire unsorted subarray on every pass to verify the max/min,
 *    so both Best Case and Worst Case remain O(N^2).
 *
 * 3. Why Selection Sort Is Unstable:
 *    Even if you change '<' to '<=' in getMaxIndex, long-range swaps across
 *    non-adjacent indices still reorder duplicate elements (for example,
 *    {4a, 4b, 1} swaps 4a with 1 -> {1, 4b, 4a}).
 * ============================================================================
 */