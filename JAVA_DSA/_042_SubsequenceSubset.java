package Java.JAVA_DSA;

import java.util.ArrayList;

/**
 * ============================================================================
 * SUBSEQUENCES & SUBSET PATTERN IN RECURSION (TAKE / IGNORE & ASCII VARIANTS)
 * ============================================================================
 * 1. The Take-It-or-Leave-It (Include / Exclude) Subset Pattern:
 *    - At each character 'ch = up.charAt(0)', branch into two recursive calls:
 *        Branch 1 (Take)  : subseq(p + ch, up.substring(1))
 *        Branch 2 (Ignore): subseq(p, up.substring(1))
 *    - Base Condition: When 'up.isEmpty()', 'p' holds one complete subsequence.
 *    - For a String of length N, this binary recursion tree generates 2^N total
 *      subsequences (including the empty subsequence "").
 * 2. Returning All Subsequences in an ArrayList (subseqRet):
 *    - Instead of printing at the leaf, creates a 1-element list containing 'p'
 *      at the base case, collects 'left' and 'right' lists from child calls,
 *      merges them via 'left.addAll(right)', and returns the combined list upward.
 * 3. Three-Way Branching with ASCII Values (subseqAscii):
 *    - Branches 3 ways per character: Take char ('p + ch'), Ignore char ('p'),
 *      or Take ASCII numeric value ('p + (ch + 0)'), generating 3^N combinations.
 * 4. Time & Space Complexity:
 *    - 2-branch subsequence: O(2^N * N) time, O(N) recursion call stack depth.
 *    - 3-branch ASCII variant: O(3^N * N) time, O(N) recursion call stack depth.
 * ============================================================================
 */
public class _042_SubsequenceSubset {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. PRINT ALL SUBSEQUENCES OF "abc" (VOID RECURSION)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Print All Subsequences of \"abc\" (subseq) ---");
        subseq("", "abc");

        // --------------------------------------------------------------------
        // 2. RETURN ALL SUBSEQUENCES IN AN ARRAYLIST (subseqRet)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Return All Subsequences as ArrayList (subseqRet) ---");
        System.out.println(subseqRet("", "abc"));

        // --------------------------------------------------------------------
        // 3. PRINT ALL SUBSEQUENCES WITH ASCII VALUES (3-WAY BRANCHING)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Subsequences with ASCII Values (subseqAscii) ---");
        subseqAscii("", "abc");

        // --------------------------------------------------------------------
        // 4. RETURN ASCII SUBSEQUENCES IN AN ARRAYLIST (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Return ASCII Subsequences as ArrayList (Counterpart) ---");
        System.out.println(subseqAsciiRet("", "ab"));
    }

    // ------------------------------------------------------------------------
    // A. VOID SUBSEQUENCE GENERATOR (PRINT AT LEAF WHEN up.isEmpty())
    // ------------------------------------------------------------------------
    static void subseq(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        // Call two recursions: either add 'ch' or ignore 'ch'
        subseq(p + ch, up.substring(1));
        subseq(p, up.substring(1));
    }

    // ------------------------------------------------------------------------
    // B. LIST-RETURNING SUBSEQUENCE GENERATOR (MERGE LEFT & RIGHT UPWARD)
    // ------------------------------------------------------------------------
    static ArrayList<String> subseqRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> left = subseqRet(p + ch, up.substring(1));
        ArrayList<String> right = subseqRet(p, up.substring(1));

        left.addAll(right);
        return left;
    }

    // ------------------------------------------------------------------------
    // C. 3-WAY BRANCHING SUBSEQUENCE WITH ASCII NUMERIC VALUES
    // ------------------------------------------------------------------------
    // Get ASCII value note (Preserved):
    /*
        char ch = 'a';
        System.out.println(ch + 0); // Prints 97 (char + int promotes to int)
    */
    static void subseqAscii(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        subseqAscii(p + ch, up.substring(1));
        subseqAscii(p, up.substring(1));
        subseqAscii(p + (ch + 0), up.substring(1));
    }

    // ------------------------------------------------------------------------
    // D. COUNTERPART HELPER: RETURN ASCII SUBSEQUENCES AS AN ARRAYLIST
    // ------------------------------------------------------------------------
    static ArrayList<String> subseqAsciiRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> first = subseqAsciiRet(p + ch, up.substring(1));
        ArrayList<String> second = subseqAsciiRet(p, up.substring(1));
        ArrayList<String> third = subseqAsciiRet(p + (ch + 0), up.substring(1));

        first.addAll(second);
        first.addAll(third);
        return first;
    }
}

/*
 * ============================================================================
 * PERSONAL SUBSET VS. SUBSEQUENCE NOTES (PRESERVED):
 * ============================================================================
 * Subset ->
 * [3, 5, 9] => subsets can be: [], [3], [5], [9], [3, 5], [3, 9], [5, 9], [3, 5, 9]
 *
 * str = "abc"
 * All the subsequences/subsets: ["abc", "ab", "ac", "a", "bc", "b", "c", ""]
 *
 * ** This pattern of taking some elements and ignoring/removing some is known
 *    as the Subset Pattern.
 *
 * - Subset      -> used for Arrays / Sets (order doesn't matter; non-adjacent allowed)
 * - Subsequence -> used for Strings (relative left-to-right order must be preserved;
 *                  non-contiguous characters allowed, unlike Substrings!)
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Parentheses Are Mandatory in 'p + (ch + 0)'!
 *    Because '+' evaluates from left to right:
 *      - 'p + (ch + 0)' evaluates '(ch + 0)' FIRST ('a' + 0 = 97), then
 *        concatenates "97" onto String 'p' -> "97".
 *      - Writing 'p + ch + 0' WITHOUT parentheses evaluates '(p + ch)' FIRST
 *        (producing String "a"), and then concatenates "0" -> "a0" instead of "97"!
 *
 * 2. Total Count Is 2^N (Including the Empty String ""):
 *    For "abc" (N = 3), 'subseqRet' returns 2^3 = 8 elements because the all-ignore
 *    branch produces "" at the end. If a problem asks only for non-empty
 *    subsequences, filter out 'p.isEmpty()' at the base case.
 *
 * 3. Subsequence vs. Substring:
 *    "ac" IS a valid subsequence of "abc" (preserves relative order, skips 'b'),
 *    whereas "ac" is NOT a substring of "abc" (substrings must be contiguous).
 * ============================================================================
 */