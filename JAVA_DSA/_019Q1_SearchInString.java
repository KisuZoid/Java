package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * LINEAR SEARCH IN A STRING: charAt(i) VS. toCharArray() ENHANCED FOR-EACH
 * ============================================================================
 * 1. String Character Traversal: Because a Java String is not directly iterable
 *    in an enhanced for-each loop ('for (char c : str)' does not compile), we
 *    either index via 'str.charAt(i)' or convert to 'str.toCharArray()'.
 * 2. Space Complexity Trade-Off:
 *    - search(value, target) using 'value.charAt(i)': O(N) time, O(1) auxiliary
 *      space (inspects characters directly without allocating extra memory).
 *    - search_enhance(value, target) using 'value.toCharArray()': O(N) time,
 *      O(N) auxiliary space (allocates a brand new char[] copy on the Heap).
 * 3. String Conversion Pipeline:
 *    'val' (String) -> 'val.toCharArray()' (char[]) -> 'Arrays.toString(...)' (String).
 * ============================================================================
 */
public class _019Q1_SearchInString {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CONVERTING STRING TO CHAR ARRAY & PRINTING READABLY
        // --------------------------------------------------------------------
        System.out.println("--- 1. String to char[] Conversion Output ---");
        String val = "Kislay";
        char target = 'K';

        // Char array conversion
        String ch = (Arrays.toString(val.toCharArray()));
        System.out.println("char[] formatted as String: " + ch);

        // --------------------------------------------------------------------
        // 2. SEARCHING CHARACTER USING charAt(i) VS. toCharArray() FOR-EACH
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Character Search Output ---");
        boolean answer1 = search(val, target);
        System.out.println("search (charAt loop):            " + answer1);

        boolean answer2 = search_enhance(val, target);
        System.out.println("search_enhance (toCharArray):    " + answer2);

        // --------------------------------------------------------------------
        // 3. RETURNING FIRST MATCHING INDEX (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Index-Returning Search Output ---");
        System.out.println("Index of 's' in \"" + val + "\": " + searchIndex(val, 's'));
        System.out.println("Index of 'z' in \"" + val + "\": " + searchIndex(val, 'z'));
    }

    // ------------------------------------------------------------------------
    // A. INDEX LOOP USING value.charAt(i) -> O(N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    static boolean search(String value, char target) {
        if (value == null || value.isEmpty()) {
            return false;
        }

        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) == target) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------------
    // B. ENHANCED FOR-EACH LOOP USING value.toCharArray() -> O(N) TIME, O(N) SPACE
    // ------------------------------------------------------------------------
    static boolean search_enhance(String value, char target) {
        if (value == null || value.isEmpty()) {
            return false;
        }

        for (char element : value.toCharArray()) {
            if (element == target) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------------
    // C. RETURN FIRST MATCHING INDEX OR -1 IF NOT FOUND (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static int searchIndex(String value, char target) {
        if (value == null || value.isEmpty()) {
            return -1;
        }

        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) == target) {
                return i; // Built-in equivalent: value.indexOf(target)
            }
        }
        return -1;
    }
}

/*
 * ============================================================================
 * PERSONAL toCharArray() & TYPE-CHECKING NOTES (PRESERVED):
 * ============================================================================
 * Arrays.toString(val.toCharArray())
 *
 * Functionality:
 * 1. val.toCharArray()
 *    -> Converts the String into a character array (char[]).
 *
 *    Example:
 *    "Hello" -> ['H', 'e', 'l', 'l', 'o']
 *
 * 2. Arrays.toString(...)
 *    -> Converts the array into a readable String format for printing.
 *
 *    Example output:
 *    [H, e, l, l, o]
 *
 * Type checking:
 * val                     -> String
 * val.toCharArray()       -> char[]
 * Arrays.toString(...)    -> String
 *
 * Check types:
 * System.out.println(val.getClass().getSimpleName());                 // String
 * System.out.println(val.toCharArray().getClass().getSimpleName());   // char[]
 * System.out.println(
 *     Arrays.toString(val.toCharArray()).getClass().getSimpleName()
 * );                                                                  // String
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Enhanced For-Each Loop Cannot Iterate Directly Over a String:
 *    Writing 'for (char c : val)' causes a compilation error ("for-each not
 *    applicable to expression type: required: array or java.lang.Iterable;
 *    found: java.lang.String"). You MUST call 'val.toCharArray()' first.
 *
 * 2. Extra Memory Allocation with toCharArray():
 *    Because Java Strings are immutable, 'val.toCharArray()' allocates a brand
 *    new char[] of length N on the Heap every time it is called (O(N) space).
 *    For very large strings where memory matters, prefer 'val.charAt(i)' (O(1) space).
 *
 * 3. String.length() (Method) vs. Array.length (Field):
 *    Strings use a method with parentheses: 'value.length()'. Arrays use a
 *    property without parentheses: 'arr.length'.
 *
 * 4. Null String Guard:
 *    Calling 'value.length()' or 'value.toCharArray()' when 'value == null'
 *    throws a NullPointerException unless guarded first.
 * ============================================================================
 */