package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * INSERTION SORT ALGORITHM: ADJACENT SWAP & SHIFT-BASED APPROACHES
 * ============================================================================
 * 1. Core Idea: Builds the final sorted array one element at a time from left
 *    to right. At step 'i', the prefix [0 .. i] is already sorted; pick the
 *    next element at 'j = i + 1' and insert it into its proper position on the
 *    sorted left-hand side (LHS).
 * 2. Adaptive Nature ('else { break; }'): Because the LHS is already sorted,
 *    the moment 'arr[j] >= arr[j - 1]', all elements further left are guaranteed
 *    to be smaller or equal—breaking early gives O(N) best-case performance.
 * 3. Stable & In-Place: Preserves relative order of duplicate elements (uses
 *    strict '<') and requires O(1) auxiliary space. Used inside hybrid sorting
 *    algorithms (like TimSort / Dual-Pivot QuickSort) for small subarrays.
 * 4. Time & Space Complexity:
 *    - Best Case Time  : O(N)   — already sorted ascending (1 comparison per pass).
 *    - Worst Case Time : O(N^2) — reverse-sorted descending (~N^2 / 2 shifts/swaps).
 *    - Auxiliary Space : O(1)   — sorts in-place without extra array allocation.
 * ============================================================================
 */
public class _026_InsertionSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. INSERTION SORT USING ADJACENT SWAPS (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Insertion Sort (Swap-Based) Output ---");
        int[] arr = {4, 5, 1, 2, 3};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        insertion(arr);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. INSERTION SORT USING ELEMENT SHIFTING (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Insertion Sort (Shift-Based Counterpart) Output ---");
        int[] arr2 = {4, 5, 1, 2, 3};
        insertionShift(arr2);
        System.out.println("After shifting: " + Arrays.toString(arr2));
    }

    // ------------------------------------------------------------------------
    // A. INSERTION SORT (SWAP-BASED LHS INSERTION) -> O(N) BEST, O(N^2) WORST
    // ------------------------------------------------------------------------
    static void insertion(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j > 0; j--) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                } else {
                    break; // LHS is already sorted; no need to check further left
                }
            }
        }
    }

    // ------------------------------------------------------------------------
    // B. HELPER: SWAP TWO ELEMENTS IN-PLACE BY INDEX
    // ------------------------------------------------------------------------
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART APPROACH: SHIFT-BASED INSERTION SORT (FEWER WRITES)
    // ------------------------------------------------------------------------
    // Instead of 3 assignments per swap, stores 'key = arr[i]', shifts larger
    // LHS elements one slot right, and writes 'key' once into its final spot.
    static void insertionShift(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}

/*
 * ============================================================================
 * PERSONAL INSERTION SORT DRY RUN & COMPLEXITY NOTES (PRESERVED):
 * ============================================================================
 * For every index, put that index element at correct index of LHS.
 *
 * Example trace: 5, 3, 4, 1, 2
 *
 * i = 0: 3, 5          (sort till index 1)
 * i = 1: 3, 4, 5       (sort till index 2)
 * i = 2: 1, 3, 4, 5    (sort till index 3)
 * i = 3: 1, 2, 3, 4, 5 (sort till index 4)
 *
 * i from 0 -> N - 2 (N -> length of array)
 * j = i + 1, j > 0, j--
 *
 * Complexity:
 *     Worst case: O(N^2)
 *     Best case : O(N)
 *
 * Why use:
 * - Adaptive: Steps get reduced if array is sorted (number of steps reduced
 *   compared to bubble sort).
 * - Stable: Equal elements keep their original relative order.
 * - Used for smaller values of N => works well when array is partially sorted
 *   -> used as part of hybrid sorting algorithms (e.g., TimSort).
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Outer Loop Upper Bound ('i < arr.length - 1'):
 *    Because the inner loop starts at 'j = i + 1', writing 'i < arr.length'
 *    instead of 'i < arr.length - 1' sets 'j = arr.length' on the final pass
 *    and throws ArrayIndexOutOfBoundsException!
 *
 * 2. Inner Loop Lower Bound ('j > 0' when comparing 'arr[j - 1]'):
 *    Because you compare 'arr[j]' with 'arr[j - 1]', 'j' MUST stop at 'j > 0'
 *    (i.e., j = 1). Using 'j >= 0' accesses 'arr[-1]' and crashes at runtime.
 *
 * 3. Stability Depends on Strict '<' (Not '<='):
 *    Using 'arr[j] < arr[j - 1]' ensures equal elements stop immediately via
 *    'else { break; }' without swapping past each other, keeping Insertion Sort
 *    100% stable.
 * ============================================================================
 */