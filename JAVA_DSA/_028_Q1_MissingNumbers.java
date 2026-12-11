package Java.JAVA_DSA;

// https://leetcode.com/problems/missing-number/description/

/**
 * ============================================================================
 * LEETCODE 268: MISSING NUMBER (CYCLIC SORT & BITWISE XOR APPROACHES)
 * ============================================================================
 * 1. Problem Statement: Given an array 'nums' containing 'n' distinct numbers
 *    in the range [0, n], return the ONLY number in the range that is missing
 *    from the array.
 * 2. Cyclic Sort Strategy (0-Based Index Mapping: correct = arr[i]):
 *    - Place every number 'x < n' at index 'x'.
 *    - Ignore 'n' itself ('arr[i] < arr.length') because index 'n' does not
 *      exist in an array of length 'n'.
 *    - Case 1: Scan indices 0..n-1; the first index where 'arr[index] != index'
 *      is the missing number (the displaced value 'n' sits at that missing slot).
 *    - Case 2: If all indices 0..n-1 match their values (e.g., {0, 1, 2, 3}),
 *      then 'n' (`arr.length`) is the missing number!
 * 3. Time & Space Complexity:
 *    - Cyclic Sort : O(N) time (at most N swaps), O(1) auxiliary space (in-place).
 *    - Bitwise XOR : O(N) time, O(1) space, and leaves input array unmodified.
 * ============================================================================
 */
public class _028_Q1_MissingNumbers {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CYCLIC SORT APPROACH (CASE 1: MISSING NUMBER INSIDE [0 .. N - 1])
        // --------------------------------------------------------------------
        System.out.println("--- 1. Cyclic Sort Missing Number Output ---");
        int[] arr = {2, 1, 0, 4};
        System.out.println("Missing in {2, 1, 0, 4}: " + missingNumber(arr));

        // --------------------------------------------------------------------
        // 2. CASE 2 EDGE CASE (MISSING NUMBER IS N = arr.length) & XOR METHOD
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Case 2 (Missing = N) & XOR Counterpart Output ---");
        int[] arrCase2 = {3, 0, 1, 2};
        System.out.println("Missing in {3, 0, 1, 2} (Cyclic Sort): " + missingNumber(arrCase2));

        int[] arrXor = {2, 1, 0, 4};
        System.out.println("Missing in {2, 1, 0, 4} (Bitwise XOR): " + missingNumberXOR(arrXor));
    }

    // ------------------------------------------------------------------------
    // A. CYCLIC SORT SOLUTION -> O(N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    public static int missingNumber(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }
        }

        // Case 1: Search for first missing number in [0 .. arr.length - 1]
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index) {
                return index;
            }
        }

        // Case 2: All indices 0..n-1 hold their matching value, so 'n' is missing
        return arr.length;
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
    // C. COUNTERPART APPROACH: BITWISE XOR -> O(N) TIME, O(1) SPACE (NON-MUTATING)
    // ------------------------------------------------------------------------
    // Because (x ^ x == 0) and (x ^ 0 == x), XORing all indices [0..n] with all
    // elements cancels out every present number, leaving only the missing one.
    public static int missingNumberXOR(int[] arr) {
        int xor = arr.length; // Include 'n' in the XOR accumulator
        for (int i = 0; i < arr.length; i++) {
            xor ^= i ^ arr[i];
        }
        return xor;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Order of Conditions in 'if (arr[i] < arr.length && arr[i] != arr[correct])':
 *    'arr[i] < arr.length' MUST come FIRST! If you write
 *    'arr[i] != arr[correct] && arr[i] < arr.length', evaluating 'arr[correct]'
 *    when 'arr[i] == arr.length' throws ArrayIndexOutOfBoundsException before
 *    the length guard ever runs.
 *
 * 2. Forgetting Case 2 ('return arr.length;'):
 *    If the input array is {0, 1, 2, 3} (length 4), every index 0..3 matches
 *    its element, so the scan loop finishes without returning—meaning 4
 *    ('arr.length') is the missing number.
 *
 * 3. Sum Formula Overflow vs. Bitwise XOR:
 *    Using Gauss's sum formula 'n * (n + 1) / 2 - sum' can overflow 32-bit 'int'
 *    if 'n' is large (~46,341+), whereas Cyclic Sort and Bitwise XOR never overflow.
 * ============================================================================
 */