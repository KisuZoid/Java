package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * RECURSIVE BUBBLE SORT (USING TWO-POINTER (r, c) RECURSION STRUCTURE)
 * ============================================================================
 * 1. Translating Iterative Bubble Sort to Recursion:
 *    - Outer pass counter -> 'r' (starts at 'arr.length - 1' and counts down to 0).
 *    - Inner adjacent index -> 'c' (starts at 0 and advances up to 'r - 1').
 * 2. How It Works:
 *    - While 'c < r': compare 'arr[c]' and 'arr[c + 1]', swap if out of order
 *      ('arr[c] > arr[c + 1]'), and recurse for the next pair '(r, c + 1)'.
 *    - When 'c == r': the largest unsorted element has bubbled into index 'r';
 *      start the next pass at '(r - 1, 0)'.
 *    - Base Condition: When 'r == 0', all passes are complete -> return.
 * 3. Time & Space Complexity:
 *    - Time Complexity  : O(N^2) comparisons/swaps.
 *    - Auxiliary Space  : O(N^2) recursion call stack frames (since each inner
 *                         step pushes a new stack frame).
 * ============================================================================
 */
public class _038_Q4_BubbleSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. RECURSIVE BUBBLE SORT (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Recursive Bubble Sort Output ---");
        // Bubble sort
        int[] arr = {4, 3, 2, 1};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        bubbleSort(arr, arr.length - 1, 0);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. RECURSIVE SELECTION SORT USING SAME (r, c) PATTERN (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Recursive Selection Sort Counterpart Output ---");
        int[] arr2 = {4, 3, 2, 1};
        selectionSortRecursive(arr2, arr2.length, 0, 0);
        System.out.println("After selection sort: " + Arrays.toString(arr2));
    }

    // ------------------------------------------------------------------------
    // A. RECURSIVE BUBBLE SORT -> O(N^2) TIME, O(N^2) CALL STACK SPACE
    // ------------------------------------------------------------------------
    static void bubbleSort(int[] arr, int r, int c) {
        if (arr == null || arr.length <= 1 || r <= 0) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[c + 1]) {
                // Swap adjacent elements
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }

            bubbleSort(arr, r, c + 1);
        } else {
            bubbleSort(arr, r - 1, 0);
        }
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART APPROACH: RECURSIVE SELECTION SORT WITH (r, c, max)
    // ------------------------------------------------------------------------
    // Tracks the index of the maximum element ('max') across [0 .. r - 1]
    // and swaps it with 'r - 1' at the end of each pass.
    static void selectionSortRecursive(int[] arr, int r, int c, int max) {
        if (arr == null || arr.length <= 1 || r <= 1) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[max]) {
                selectionSortRecursive(arr, r, c + 1, c);
            } else {
                selectionSortRecursive(arr, r, c + 1, max);
            }
        } else {
            // Swap maximum element found into its final sorted position (r - 1)
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;

            selectionSortRecursive(arr, r - 1, 0, 0);
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'r' Must Start at 'arr.length - 1' (NOT 'arr.length'):
 *    Because the inner comparison accesses 'arr[c + 1]', 'c' must stop strictly
 *    before the last valid index ('arr.length - 1'). Starting 'r = arr.length - 1'
 *    guarantees that when 'c = r - 1', 'c + 1' equals 'arr.length - 1'—never
 *    throwing ArrayIndexOutOfBoundsException!
 *
 * 2. Empty Array Guard ('arr.length == 0'):
 *    If 'arr' is empty ({}), 'arr.length - 1' evaluates to '-1'. Checking only
 *    'if (r == 0) return;' would skip '-1 == 0' and compare '0 < -1' (false),
 *    calling 'bubbleSort(arr, -2, 0)' infinitely! Always guard 'r <= 0' (or
 *    'arr.length <= 1').
 *
 * 3. Call Stack Depth Is O(N^2) (Not O(N)):
 *    Because each inner step 'bubbleSort(arr, r, c + 1)' pushes a brand-new
 *    frame onto the Call Stack until 'r == 0', sorting an array of ~200+
 *    elements with this recursive version can trigger StackOverflowError.
 * ============================================================================
 */