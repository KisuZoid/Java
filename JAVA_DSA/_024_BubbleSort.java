package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * BUBBLE SORT (SINKING / EXCHANGE SORT) & SORTING STABILITY
 * ============================================================================
 * 1. Core Idea: Repeatedly steps through the array, compares adjacent elements
 *    ('arr[j]' and 'arr[j - 1]'), and swaps them if they are in the wrong order.
 *    After pass 'i', the 'i'-th largest element settles into its final sorted
 *    position at the end ('arr.length - 1 - i').
 * 2. Early-Exit Optimization ('swapped' flag): If a full inner pass completes
 *    with zero swaps ('!swapped'), the array is already sorted—breaking early
 *    improves Best Case Time Complexity from O(N^2) down to O(N).
 * 3. In-Place & Stable Algorithm:
 *    - In-Place: Mutates the original array directly with O(1) auxiliary space.
 *    - Stable: Preserves the relative order of duplicate/equal elements because
 *      swaps happen strictly on '<' (never '<=').
 * 4. Time & Space Complexity:
 *    - Best Case Time  : O(N)   — already sorted ascending (1 pass, N-1 comparisons).
 *    - Worst Case Time : O(N^2) — sorted in reverse/descending order (~N^2 / 2 swaps).
 *    - Auxiliary Space : O(1)   — constant extra memory.
 * ============================================================================
 */
public class _024_BubbleSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. ASCENDING BUBBLE SORT (WITH EARLY-EXIT OPTIMIZATION)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Ascending Bubble Sort Output ---");
        int[] arr = {2, 3, 4, 1, 3, 9, 7, 8};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        bubble(arr);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. DESCENDING BUBBLE SORT (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Descending Bubble Sort Output ---");
        int[] descArr = {2, 3, 4, 1, 3, 9, 7, 8};
        bubbleDescending(descArr);
        System.out.println("Descending:     " + Arrays.toString(descArr));
    }

    // ------------------------------------------------------------------------
    // A. ASCENDING BUBBLE SORT -> O(N) BEST, O(N^2) WORST, O(1) SPACE
    // ------------------------------------------------------------------------
    static void bubble(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        boolean swapped;
        // Run the steps n - 1 times (Note: 'i < arr.length - 1' is sufficient since the last 1 element is auto-sorted)
        for (int i = 0; i < arr.length; i++) {
            swapped = false;
            // For each step, max item will come at the last respective index
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    // Swap adjacent elements
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swapped = true;
                }
            }

            // If not swapped for a particular value of i, it means the array is sorted, hence stop
            if (!swapped) { // !false = true
                break;
            }
        }
    }

    // ------------------------------------------------------------------------
    // B. DESCENDING BUBBLE SORT (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static void bubbleDescending(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 1; j < arr.length - i; j++) {
                // Flip '<' to '>' so smaller elements sink to the right
                if (arr[j] > arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}

/*
 * ============================================================================
 * PERSONAL BUBBLE SORT & STABILITY NOTES (PRESERVED):
 * ============================================================================
 * For first round, largest element goes into end.
 * For second pass, second largest element goes into the second to last index.
 * .
 * .
 * .
 * For Nth pass --> array will be sorted.
 *
 * TC: O(N) best case    --> array is already sorted
 *     O(N^2) worst case --> sorted in opposite order
 * SC: O(1)              --> no extra space is required (i.e., copying the array is not required)
 * As the size grows, the number of comparisons also grows --> time complexity.
 *
 * Note: When j never swaps for a pass --> array is sorted, end the program.
 *
 * Aka "sinking sort" or "exchange sort"
 *
 * 1. Stable Sorting:
 * A sorting algorithm is stable when equal elements maintain their original
 * order after sorting.
 * Examples:
 * - Bubble Sort
 * - Insertion Sort
 * - Merge Sort
 * - Counting Sort
 *
 * Example:
 * Before: A(80), B(70), C(80)
 * After:  B(70), A(80), C(80)
 * -> A remains before C, so it is stable.
 *
 * 2. Unstable Sorting:
 * A sorting algorithm is unstable when equal elements may change their original
 * order.
 * Examples:
 * - Selection Sort
 * - Quick Sort
 * - Heap Sort
 *
 * Example:
 * Before: A(80), B(70), C(80)
 * After:  B(70), C(80), A(80)
 * -> A and C changed order, so it is unstable.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Use Strict '<' (NOT '<=') to Keep Bubble Sort Stable:
 *    If you write 'if (arr[j] <= arr[j - 1])', equal adjacent elements get
 *    swapped on every pass—destroying Bubble Sort's stability AND causing an
 *    infinite-feeling redundant pass even on arrays with duplicate values!
 *
 * 2. Inner Loop Starting Index ('j = 1' with 'arr[j - 1]'):
 *    Because you compare 'arr[j]' with 'arr[j - 1]', 'j' MUST start at 1 (never 0),
 *    or 'arr[0 - 1]' (`arr[-1]`) throws ArrayIndexOutOfBoundsException.
 *
 * 3. Forgetting the 'swapped' Flag Degrades Best Case to O(N^2):
 *    Without 'boolean swapped' and 'if (!swapped) break;', Bubble Sort blindly
 *    runs all N - 1 passes even on an already-sorted array, turning its best-case
 *    time complexity from O(N) into O(N^2).
 * ============================================================================
 */