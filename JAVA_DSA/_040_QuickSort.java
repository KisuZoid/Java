package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * QUICK SORT ALGORITHM (DIVIDE & CONQUER PARTITIONING) & HYBRID TIMSORT
 * ============================================================================
 * 1. Core Idea (Hoare-Style Two-Pointer Partitioning around Middle Pivot):
 *    - Pick a pivot element (here 'pivot = nums[m]' where 'm = s + (e - s) / 2').
 *    - Move 's' right while 'nums[s] < pivot' and move 'e' left while
 *      'nums[e] > pivot'. Swap out-of-place pairs whenever 's <= e', then
 *      advance 's++' and 'e--'.
 *    - After the loop finishes ('s > e'), all elements in [low .. e] are <= pivot
 *      and all elements in [s .. hi] are >= pivot. Recursively sort both halves!
 * 2. Why QuickSort Is Preferred for Arrays & MergeSort for Linked Lists:
 *    - QuickSort is IN-PLACE (O(log N) stack space, zero auxiliary heap array)
 *      and has great CPU cache locality on contiguous arrays.
 *    - MergeSort is STABLE and preferred for Linked Lists (nodes aren't contiguous
 *      in memory, so pointer relinking merges in O(1) extra space without random access).
 * 3. Java's Built-in Arrays.sort():
 *    - Uses Dual-Pivot Quicksort for primitive arrays (int[], double[]) and
 *      TimSort (Merge Sort + Insertion Sort) for Object arrays (String[], Integer[]).
 * 4. Time & Space Complexity:
 *    - Best & Average Case Time : O(N log N) — balanced partitions T(N) = 2T(N/2) + O(N).
 *    - Worst Case Time          : O(N^2) — skewed partitions T(N) = T(N - 1) + O(N).
 *    - Auxiliary Space          : O(log N) average recursion stack (O(N) worst case).
 * ============================================================================
 */
public class _040_QuickSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. TWO-POINTER MIDDLE-PIVOT QUICKSORT (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. QuickSort (Middle Pivot Two-Pointer) Output ---");
        int[] arr = {2, 3, 1};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // Built-in Java Arrays.sort() note (Preserved):
        Arrays.sort(arr); // Implementation Note: The sorting algorithm is a Dual-Pivot Quicksort by Vladimir Yaroslavskiy, Jon Bentley, and Joshua Bloch. This algorithm offers O(n log(n)) performance on all data sets, and is typically faster than traditional (one-pivot) Quicksort implementations.

        // --------------------------------------------------------------------
        // 2. LOMUTO END-PIVOT PARTITION QUICKSORT (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. QuickSort (Lomuto Partition Counterpart) Output ---");
        int[] arr2 = {5, 4, 3, 2, 1, 3};
        quickSortLomuto(arr2, 0, arr2.length - 1);
        System.out.println("After Lomuto QuickSort: " + Arrays.toString(arr2));
    }

    // ------------------------------------------------------------------------
    // A. HOARE-STYLE TWO-POINTER QUICKSORT (MIDDLE PIVOT) -> O(N log N) AVG
    // ------------------------------------------------------------------------
    static void quickSort(int[] nums, int low, int hi) {
        if (nums == null || low >= hi) {
            return;
        }

        int s = low;
        int e = hi;
        int m = s + (e - s) / 2;
        int pivot = nums[m];

        while (s <= e) {
            // Also a reason why if it is already sorted, it will not swap unnecessarily
            while (nums[s] < pivot) {
                s++;
            }
            while (nums[e] > pivot) {
                e--;
            }

            if (s <= e) {
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;

                s++;
                e--;
            }
        }

        // Now pivot partition is complete ([low .. e] <= pivot <= [s .. hi]); sort both halves
        quickSort(nums, low, e);
        quickSort(nums, s, hi);
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART APPROACH: LOMUTO PARTITION QUICKSORT (LAST-ELEMENT PIVOT)
    // ------------------------------------------------------------------------
    // Places pivot 'nums[hi]' at its exact final index 'pIndex', then sorts
    // [low .. pIndex - 1] and [pIndex + 1 .. hi].
    static void quickSortLomuto(int[] nums, int low, int hi) {
        if (nums == null || low >= hi) {
            return;
        }
        int pIndex = partitionLomuto(nums, low, hi);
        quickSortLomuto(nums, low, pIndex - 1);
        quickSortLomuto(nums, pIndex + 1, hi);
    }

    private static int partitionLomuto(int[] nums, int low, int hi) {
        int pivot = nums[hi];
        int i = low - 1; // Boundary of elements <= pivot

        for (int j = low; j < hi; j++) {
            if (nums[j] <= pivot) {
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        // Place pivot into its exact sorted slot (i + 1)
        int temp = nums[i + 1];
        nums[i + 1] = nums[hi];
        nums[hi] = temp;
        return i + 1;
    }
}

/*
 * ============================================================================
 * PERSONAL QUICKSORT LOGIC, RECURRENCE & HYBRID SORT NOTES (PRESERVED):
 * ============================================================================
 * Logic:
 *     Choose pivot -> choose any element as pivot.
 *     -> After the partition pass, all elements less than pivot will be at
 *        the LHS of pivot, and all elements greater than pivot will be at
 *        the RHS of pivot.
 *
 *     Here, after every pass, pivot is at its correct position/partition.
 *
 *     # How to pick pivot:
 *         - Random element
 *         - Corner element
 *         - Middle element
 *
 *     Recurrence relation: T(n) = T(k) + T(n - k - 1) + O(n)
 *
 *     When k is 0 (worst case => one side of pivot is empty):
 *         T(n) = T(n - 1) + O(n)  ->  TC: O(n^2)
 *
 *     Best case:
 *         T(n) = T(n / 2) + T(n / 2) + O(n)  ->  TC: O(n log n)
 *
 * Note:
 *     1. Not stable (equal elements can swap across the pivot).
 *     2. In-place -> that is why it is preferred for arrays instead of Merge Sort;
 *        Merge Sort is better for Linked Lists due to non-contiguous memory allocation.
 *
 * Hybrid Sorting Algorithm (TimSort):
 *     Merge Sort + Insertion Sort (works very well with partially sorted data).
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Inner Partition Loops MUST Use Strict '<' and '>' (NEVER '<=' or '>='):
 *    In 'while (nums[s] < pivot) s++;' and 'while (nums[e] > pivot) e--;',
 *    using '<=' or '>=' on an array of identical elements (e.g., {5, 5, 5, 5})
 *    would push 's' past 'hi' (or 'e' below 'low') and crash with
 *    ArrayIndexOutOfBoundsException! Strict '<' and '>' stop at 'pivot' itself
 *    as a natural sentinel.
 *
 * 2. Recursive Calls Must Use '(low, e)' and '(s, hi)' (NOT 'm - 1' / 'm + 1'):
 *    In your Hoare-style partition, 'pivot' can move during swaps, so 'm' is
 *    NO LONGER the pivot's final index after the while loop—'e' and 's' have
 *    crossed ('e < s'), so the two subarrays are strictly '[low .. e]' and
 *    '[s .. hi]'.
 *
 * 3. QuickSort Is Unstable & Has O(N^2) Worst-Case Time:
 *    If you need guaranteed O(N log N) worst-case time or stability (preserving
 *    original order of duplicate keys), use Merge Sort instead.
 * ============================================================================
 */