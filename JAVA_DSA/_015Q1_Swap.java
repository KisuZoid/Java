package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * ARRAY ELEMENT SWAPPING & IN-PLACE TWO-POINTER REVERSAL
 * ============================================================================
 * 1. In-Place Array Swap: Because Java passes array references by value,
 *    modifying elements via 'array[index1]' and 'array[index2]' inside a
 *    helper method directly mutates the original array on the Heap.
 * 2. Two-Pointer Technique (start & end): Places one pointer at index 0 and
 *    another at index (length - 1), swapping elements while moving inward
 *    until 'start >= end'.
 * 3. Time & Space Complexity: Reversing an array of size N takes O(N) time
 *    (N/2 swaps) and O(1) auxiliary space (in-place, no extra array needed).
 * ============================================================================
 */
// Swap the element using array
public class _015Q1_Swap {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. SWAPPING TWO ELEMENTS BY INDEX IN AN ARRAY
        // --------------------------------------------------------------------
        System.out.println("--- 1. Array Index Swap Output ---");
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Before swap: " + Arrays.toString(arr));

        swap(arr, 1, 3); // Swaps elements at index 1 (value 2) and index 3 (value 4)

        System.out.println("After Swap: " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. IN-PLACE ARRAY REVERSAL (TWO-POINTER APPROACH)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. In-Place Array Reverse Output ---");
        reverse(arr);

        // --------------------------------------------------------------------
        // 3. PARTIAL / RANGE REVERSE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Useful in DSA problems like Rotating an Array by K steps.
        System.out.println("\n--- 3. Range Reverse (Indices 0 to 3) Output ---");
        reverseRange(arr, 0, 3);
        System.out.println("After reversing index 0..3: " + Arrays.toString(arr));
    }

    // ------------------------------------------------------------------------
    // A. SWAP HELPER METHOD (MODIFIES ARRAY IN-PLACE ON HEAP)
    // ------------------------------------------------------------------------
    static void swap(int[] array, int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    // ------------------------------------------------------------------------
    // B. TWO-POINTER FULL ARRAY REVERSAL
    // ------------------------------------------------------------------------
    static void reverse(int[] array) {
        int end = array.length - 1;
        int start = 0;

        // Alternative for-loop approach (Preserved Note):
        // Note: In your commented loop below, the increment variable was written as 'i++' instead of 'start++'.
        // for (start = 0; start < array.length / 2; start++) {
        //     swap(array, start, end);
        //     end--;
        // }

        // or

        while (start < end) {
            swap(array, start, end);
            start++;
            end--;
        }
        System.out.println("Reverse: " + Arrays.toString(array));
    }

    // ------------------------------------------------------------------------
    // C. TWO-POINTER SUB-ARRAY RANGE REVERSAL (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static void reverseRange(int[] array, int start, int end) {
        while (start < end) {
            swap(array, start, end);
            start++;
            end--;
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Index Out of Bounds in swap(arr, index1, index2):
 *    Passing negative indices or indices >= arr.length throws an
 *    ArrayIndexOutOfBoundsException at runtime. Always ensure
 *    0 <= index1 < arr.length and 0 <= index2 < arr.length.
 *
 * 2. Null or Empty Array Handling:
 *    If 'arr == null', accessing 'arr.length' throws a NullPointerException.
 *    If 'arr.length == 0' or 'arr.length == 1', 'start < end' (0 < -1 or 0 < 0)
 *    evaluates to false immediately, safely leaving the array unchanged.
 *
 * 3. Loop Variable Typo in Commented For-Loop:
 *    In your preserved commented-out for-loop:
 *        for (start = 0; start < array.length/2; i++)
 *    Notice 'i++' would cause a compilation error because 'start' was initialized
 *    instead of 'i'. Using 'while (start < end)' avoids half-length math and is
 *    easier to reuse for sub-array ranges.
 * ============================================================================
 */