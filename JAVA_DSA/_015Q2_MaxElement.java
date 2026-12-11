package Java.JAVA_DSA;

/**
 * ============================================================================
 * FINDING MAXIMUM (AND MINIMUM) ELEMENT IN AN ARRAY & SUB-ARRAY RANGE
 * ============================================================================
 * 1. Linear Scan Approach: Tracks the running maximum while iterating through
 *    the array once, comparing each element against the current best.
 * 2. Method Overloading in DSA: Uses two overloaded 'max(...)' methods—one for
 *    the entire array and another for a specific index range [index1, index2).
 * 3. Initial Maximum Choice: Initializing 'maximum = array[0]' (or
 *    'array[index1]' for ranges) works for both positive AND negative numbers,
 *    unlike initializing to 0.
 * 4. Time & Space Complexity: Runs in O(N) time and O(1) auxiliary space.
 * ============================================================================
 */
public class _015Q2_MaxElement {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. MAXIMUM ELEMENT IN THE ENTIRE ARRAY
        // --------------------------------------------------------------------
        System.out.println("--- 1. Full Array Max Element Output ---");
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 45, 32, 28, 15, 40, 521, 45, 55};
        System.out.println("Max in entire array: " + max(arr));

        // --------------------------------------------------------------------
        // 2. MAXIMUM ELEMENT IN A GIVEN RANGE (WITH BOUNDARY CHECK)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Range Max Element Output ---");
        System.out.println("Max in range [4, 15): " + max(arr, 4, 15));
        System.out.println("Out-of-bounds range [4, 41): " + max(arr, 4, 41));

        // --------------------------------------------------------------------
        // 3. MINIMUM ELEMENT IN ARRAY (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Full Array Min Element Output ---");
        System.out.println("Min in entire array: " + min(arr));
    }

    // ------------------------------------------------------------------------
    // A. OVERLOADED max(array): FINDS MAXIMUM ACROSS ENTIRE ARRAY
    // ------------------------------------------------------------------------
    static int max(int[] array) {
        // Initial approach (Preserved Note):
        // int maximum = 0;
        //
        // for (int i = 0; i < array.length; i++) {
        //     if (maximum > array[i]) {
        //         continue;
        //     } else {
        //         maximum = array[i];
        //     }
        // }

        // or (Better: starts at array[0], so negative arrays also return the true max)

        if (array == null || array.length == 0) {
            return -1; // Edge case guard for null or empty array
        }

        int maximum = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximum) {
                maximum = array[i];
            }
        }

        return maximum;
    }

    // ------------------------------------------------------------------------
    // B. OVERLOADED max(array, index1, index2): FINDS MAXIMUM IN [index1, index2)
    // ------------------------------------------------------------------------
    static int max(int[] array, int index1, int index2) {
        if (array == null || array.length == 0) {
            return -1;
        }

        // Also guard against negative start index or inverted range (index1 >= index2)
        if (index1 < 0 || index1 >= index2 || index2 > array.length) {
            System.out.println("Boundary");
            return -1;
        }

        int maximum = array[index1]; // Better than 0 so negative sub-arrays work properly

        for (int i = index1; i < index2; i++) {
            if (maximum > array[i]) {
                continue;
            } else {
                maximum = array[i];
            }
        }
        return maximum;
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART HELPER: FINDS MINIMUM ACROSS ENTIRE ARRAY
    // ------------------------------------------------------------------------
    static int min(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }

        int minimum = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < minimum) {
                minimum = array[i];
            }
        }
        return minimum;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Never Initialize 'maximum = 0' for General Integer Arrays:
 *    If an array contains only negative numbers (e.g., {-10, -5, -20}),
 *    initializing 'maximum = 0' falsely returns 0 instead of -5! Always
 *    initialize 'maximum = array[0]' (or Integer.MIN_VALUE).
 *
 * 2. Half-Open [index1, index2) vs. Inclusive [index1, index2] Range Bounds:
 *    In your range loop 'for (int i = index1; i < index2; i++)', 'index2' is
 *    EXCLUSIVE (so 'index2 <= array.length' is valid because 'i' stops at
 *    index2 - 1). If you ever change '<' to '<=', you must tighten the check
 *    to 'index2 < array.length' to avoid ArrayIndexOutOfBoundsException.
 *
 * 3. Incomplete Boundary Checks on index1:
 *    Checking only 'index2 <= array.length' misses invalid cases like
 *    'index1 < 0' (e.g., max(arr, -2, 5)) or 'index1 > index2' (e.g., max(arr, 8, 3)).
 *    Always validate '0 <= index1 && index1 < index2 && index2 <= array.length'.
 *
 * 4. Returning -1 on Error When -1 Can Be a Valid Element:
 *    In DSA problems where -1 can appear inside the array, returning -1 as an
 *    error flag can be ambiguous; throwing IllegalArgumentException or returning
 *    Integer.MIN_VALUE is often cleaner in production code.
 * ============================================================================
 */