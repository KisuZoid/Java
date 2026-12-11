package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * RECURSIVE SELECTION SORT: VALUE-TRACKING VS. INDEX-ARGUMENT APPROACHES
 * ============================================================================
 * 1. Core Idea: Recursively find the largest element in the unsorted prefix
 *    and swap it into its final sorted position at the right end of that pass.
 * 2. Two Recursive Implementations Compared:
 *    - Approach 1 (selectionSort): Tracks the largest VALUE in argument 'largest'
 *      and stores its position in a class-level 'static int largestIndex' across
 *      [0 .. r] ('c <= r'), then swaps 'arr[r]' with 'arr[largestIndex]'.
 *    - Approach 2 (Sort — Cleaner & Stateless): Passes the INDEX of the maximum
 *      element ('max', initialized to 0) directly as a recursive parameter across
 *      [0 .. r - 1] ('c < r'), then swaps 'arr[max]' with 'arr[r - 1]'.
 * 3. Time & Space Complexity:
 *    - Best & Worst Case Time : O(N^2) comparisons, at most N swaps.
 *    - Auxiliary Space        : O(N^2) recursion call stack depth (each column
 *                               increment pushes a new stack frame).
 * ============================================================================
 */
public class _038_Q5_SelectionSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. APPROACH 1: RECURSIVE SELECTION SORT WITH STATIC largestIndex
        // --------------------------------------------------------------------
        System.out.println("--- 1. selectionSort (Value + Static Index) Output ---");
        int[] arr = {4, 3, 4, 5, 6, 7, 8, 846, 33};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        selectionSort(arr, arr.length - 1, 0, 0);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. APPROACH 2: STATELESS RECURSIVE SELECTION SORT (Sort)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Sort (Pure Index Argument 'max') Output ---");
        int[] arr1 = {4, 3, 4, 5, 6, 7, 8, 846, 33};
        Sort(arr1, arr1.length, 0, 0);
        System.out.println("After sorting:  " + Arrays.toString(arr1));
    }

    // ------------------------------------------------------------------------
    // A. APPROACH 1: TRACKING LARGEST VALUE + STATIC largestIndex
    // ------------------------------------------------------------------------
    static int largestIndex = 0;

    static void selectionSort(int[] arr, int r, int c, int largest) {
        if (arr == null || arr.length <= 1 || r <= 0) {
            return;
        }
        if (c <= r) {
            if (largest < arr[c]) {
                largest = arr[c];
                largestIndex = c;
            }
            selectionSort(arr, r, c + 1, largest);
        } else {
            // Swap largest element into its final sorted index 'r'
            int temp = arr[r];
            arr[r] = arr[largestIndex];
            arr[largestIndex] = temp;

            largestIndex = 0; // Reset static index before next pass
            selectionSort(arr, r - 1, 0, 0);
        }
    }

    // or

    // ------------------------------------------------------------------------
    // B. APPROACH 2: PURE RECURSIVE SELECTION SORT USING 'max' INDEX ARGUMENT
    // ------------------------------------------------------------------------
    // Notice how passing 'max' (index) avoids needing any external static variable
    // AND works for negative numbers too (because it compares arr[c] > arr[max])!
    static void Sort(int[] arr, int r, int c, int max) {
        if (arr == null || arr.length <= 1 || r <= 1) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[max]) {
                Sort(arr, r, c + 1, c);
            } else {
                Sort(arr, r, c + 1, max);
            }
        } else {
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;

            Sort(arr, r - 1, 0, 0);
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why Approach 2 (Sort) Beats Approach 1 (selectionSort) on Edge Cases:
 *    In Approach 1 ('selectionSort'):
 *      (a) 'largest' is initialized to '0' (not 'arr[0]' or 'Integer.MIN_VALUE').
 *          If an array contains only negative numbers (e.g., {-5, -2, -9}),
 *          'largest < arr[c]' (0 < -5) is NEVER true, leaving 'largestIndex'
 *          stale!
 *      (b) Because 'static int largestIndex' is shared at the class level,
 *          calling 'selectionSort' on a second array without resetting
 *          'largestIndex = 0' can carry over an out-of-bounds index from a
 *          larger previous array!
 *    Approach 2 ('Sort') solves both issues cleanly by passing 'max = 0' (an
 *    index, not a value) directly through the recursive arguments.
 *
 * 2. Matching Bounds ('r = arr.length - 1' with 'c <= r' vs. 'r = arr.length' with 'c < r'):
 *    - In 'selectionSort': 'r' is the last valid index ('arr.length - 1'), so
 *      it checks 'c <= r' and swaps with 'arr[r]'.
 *    - In 'Sort': 'r' is the unsorted subarray length ('arr.length'), so it
 *      checks 'c < r' and swaps with 'arr[r - 1]'.
 *    Never mix the two conventions, or you will trigger ArrayIndexOutOfBoundsException!
 * ============================================================================
 */