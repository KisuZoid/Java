package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * PASSING ARRAYS (REFERENCE TYPES) TO FUNCTIONS: STACK & HEAP BEHAVIOR
 * ============================================================================
 * 1. Stack vs. Heap Allocation:
 *    - Reference variables ('nums' in main, 'arr' in change) live on the Stack.
 *    - The actual array object ({1, 2, 3, 4, 5}) lives on the Heap.
 * 2. Pass-by-Value of the Reference:
 *    - When passing 'nums' into 'change(int[] arr)', Java copies the memory
 *      reference (address) into 'arr'. Both 'nums' and 'arr' now point to the
 *      exact same Heap array.
 * 3. Mutating Elements vs. Reassigning the Reference:
 *    - Mutating an index ('arr[0] = 99') modifies the shared Heap array, so
 *      the change persists in 'main()'.
 *    - Reassigning the parameter ('arr = new int[]{...}') only points the local
 *      Stack variable 'arr' to a new Heap object, leaving 'nums' untouched.
 * ============================================================================
 */
public class _016_PassinFunc {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. STACK REFERENCE VS. HEAP ARRAY OBJECT
        // --------------------------------------------------------------------
        System.out.println("--- 1. Array Reference & Initial Contents ---");
        int[] nums = {1, 2, 3, 4, 5};

        System.out.println(nums);    // Prints type + '@' + hashcode (e.g., [I@6d06d69c), not elements
        System.out.println(nums[0]); // Gives the value at index 0 of the array

        System.out.println("Before change(): " + Arrays.toString(nums));

        // --------------------------------------------------------------------
        // 2. MUTATING HEAP ARRAY THROUGH COPIED REFERENCE
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Mutating Element Inside Function ---");
        // Change the 0th index --> as reference variable is pointing to the same array
        // in memory, it will change the value at 0th index of the original array,
        // as both of them are pointing to the same array in memory.
        change(nums);
        System.out.println("After change():  " + Arrays.toString(nums));

        // --------------------------------------------------------------------
        // 3. REASSIGNING PARAMETER REFERENCE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Shows that Java is pass-by-value even for object/array references.
        System.out.println("\n--- 3. Reassigning Parameter Reference Inside Function ---");
        reassign(nums);
        System.out.println("After reassign(): " + Arrays.toString(nums) + " (Original nums unchanged!)");
    }

    // ------------------------------------------------------------------------
    // A. MUTATING SHARED HEAP OBJECT (VISIBLE TO CALLER)
    // ------------------------------------------------------------------------
    static void change(int[] arr) {
        arr[0] = 99;
    }

    // ------------------------------------------------------------------------
    // B. REASSIGNING LOCAL REFERENCE VARIABLE (NOT VISIBLE TO CALLER)
    // ------------------------------------------------------------------------
    static void reassign(int[] arr) {
        // Points local Stack reference 'arr' to a brand new Heap array;
        // 'nums' in main() still points to {99, 2, 3, 4, 5}.
        arr = new int[]{100, 200, 300};
    }
}

/*
 * ============================================================================
 * PERSONAL STACK & HEAP REFERENCE NOTES (PRESERVED):
 * ============================================================================
 * - 'arr' and 'nums' are reference variables which are pointing to the same
 *   array in memory. So when we change the value at 0th index of 'arr', it will
 *   change the value at 0th index of 'nums' as well, as both of them are
 *   pointing to the same array in memory.
 *
 * - 'arr' and 'nums' are in stack memory and they are reference variables which
 *   are pointing to the same array in heap memory:
 *
 *       STACK                          HEAP
 *     +-------+                    +---------------+
 *     | nums  | -----------------> | {1, 2, 3, 4, 5}|
 *     +-------+              ^     +---------------+
 *     | arr   | -------------+
 *     +-------+
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. System.out.println(nums) Prints Type + Hashcode, Not Raw Memory Address:
 *    Printing an array reference directly outputs something like '[I@6d06d69c'
 *    ('[' = 1D array, 'I' = int, '@' + hexadecimal identity hashcode). The JVM
 *    abstracts actual physical RAM addresses for security and garbage collection.
 *
 * 2. Unintended Side Effects (Defensive Copying):
 *    Because passing an array lets any helper method mutate your original data,
 *    pass a copy using 'Arrays.copyOf(nums, nums.length)' if a function should
 *    not modify the caller's array.
 *
 * 3. Strings Are Immutable Even Though They Are Passed the Same Way:
 *    Unlike 'int[]', a 'String' has no mutator methods—redefining 's = "new";'
 *    inside a method only reassigns the local Stack reference, leaving the
 *    caller's String unchanged.
 * ============================================================================
 */