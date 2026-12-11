package Java.JAVA_DSA;

/**
 * ============================================================================
 * LINEAR SEARCH WITHIN A SPECIFIC INDEX RANGE [start_index, end_index)
 * ============================================================================
 * 1. Range-Bounded Linear Search: Instead of scanning the entire String or
 *    array from 0 to length - 1, restricts the loop strictly between
 *    'start_index' and 'end_index'.
 * 2. String Character Access (value.charAt(i)): Strings in Java do not support
 *    bracket indexing ('value[i]'); use 'value.charAt(i)' to inspect each char
 *    at index 'i'.
 * 3. Half-Open [start, end) vs. Inclusive [start, end]:
 *    - Using 'i < end_index' checks indices from 'start_index' up to
 *      'end_index - 1' (matching Java's substring(start, end) convention).
 *    - Using 'i <= end_index' includes 'end_index' itself.
 * 4. Time & Space Complexity: O(end - start) worst-case time (bounded by O(N)),
 *    O(1) best-case time, and O(1) auxiliary space.
 * ============================================================================
 */
public class _019Q2_SearchInRange {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. SEARCHING A CHARACTER IN A STRING WITHIN [start, end)
        // --------------------------------------------------------------------
        System.out.println("--- 1. String Range Search Output ---");
        String val = "Kislay";
        char target = 'K';
        int start = 0;
        int end = 3;

        boolean answer = search(val, target, start, end);
        System.out.println("Is '" + target + "' in \"" + val + "\" [" + start + ", " + end + "): " + answer);

        // --------------------------------------------------------------------
        // 2. SEARCHING AN INTEGER IN AN ARRAY RANGE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Integer Array Range Search (Inclusive) Output ---");
        int[] nums = {18, 12, -7, 3, 14, 28};
        System.out.println("Index of 3 in:  " + searchInArrayRange(nums, 3, 1, 4));
        System.out.println("Index of 18 in: " + searchInArrayRange(nums, 18, 1, 4));
    }

    // ------------------------------------------------------------------------
    // A. STRING CHARACTER RANGE SEARCH [start_index, end_index) -> BOOLEAN
    // ------------------------------------------------------------------------
    static boolean search(String value, char target, int start_index, int end_index) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        if (start_index < 0 || end_index > value.length() || start_index > end_index) {
            return false; // Boundary guard
        }

        for (int i = start_index; i < end_index; i++) {
            if (value.charAt(i) == target) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------------
    // B. ARRAY RANGE SEARCH [start, end] INCLUSIVE -> RETURNS INDEX OR -1
    // ------------------------------------------------------------------------
    static int searchInArrayRange(int[] arr, int target, int start, int end) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        if (start < 0 || end >= arr.length || start > end) {
            return -1; // Boundary guard for inclusive 'end'
        }

        for (int index = start; index <= end; index++) {
            if (arr[index] == target) {
                return index;
            }
        }
        return -1;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Exclusive (< end_index) vs. Inclusive (<= end_index) Upper Bound:
 *    In your 'search' method ('i < end_index'), 'end_index' is EXCLUSIVE—so
 *    passing start = 0, end = 3 checks indices 0, 1, 2 ('K', 'i', 's') and
 *    stops BEFORE index 3 ('l'). Make sure you know whether a problem defines
 *    the range as [start, end) or [start, end].
 *
 * 2. StringIndexOutOfBoundsException / ArrayIndexOutOfBoundsException:
 *    If a caller passes 'start_index < 0' or 'end_index > value.length()' (or
 *    'end >= arr.length' when using '<='), calling 'value.charAt(i)' crashes
 *    at runtime. Always validate range bounds before starting the loop.
 *
 * 3. Case Sensitivity in char Comparisons ('K' != 'k'):
 *    Comparing 'value.charAt(i) == target' is case-sensitive ('K' == 'k' is
 *    false). For case-insensitive character search, compare
 *    'Character.toLowerCase(value.charAt(i)) == Character.toLowerCase(target)'.
 * ============================================================================
 */