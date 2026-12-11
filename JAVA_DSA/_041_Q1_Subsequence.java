package Java.JAVA_DSA;

import java.util.ArrayList;

/**
 * ============================================================================
 * RECURSION ON STRINGS: CHARACTER/SUBSTRING REMOVAL & PROCESSED/UNPROCESSED (p/up)
 * ============================================================================
 * 1. Core Recursive String Filtering Pattern (Processed 'p' / Unprocessed 'up'):
 *    - 'p'  (Processed)   : The answer accumulated so far (passed down in arguments).
 *    - 'up' (Unprocessed) : The remaining input string yet to be inspected.
 *    - Base Condition     : When 'up.isEmpty()', all characters have been processed.
 * 2. Two Ways to Build the Result:
 *    - Approach 1 (Argument Passing: skip(p, up)): Carries 'p' down into future
 *      calls and prints/returns 'p' at the leaf.
 *    - Approach 2 (Return Value Merging: skip(up)): Builds the result on the way
 *      UP the call stack ('ch + skip(up.substring(1))').
 * 3. Pre-Recursive vs. Post-Recursive Append (removal vs. removal1):
 *    - Appending BEFORE 'removal(str, index + 1)' builds the string forward ("bzzh").
 *    - Appending AFTER 'removal1(str, index + 1)' builds it on stack unwind ("hzzb").
 * 4. Substring Skipping (skipApple & skipAppNotApple):
 *    - Uses 'up.startsWith("apple")' + 'up.substring(5)' to jump past an entire
 *      matched word at once instead of advancing by 1 character.
 * 5. Time & Space Complexity: O(N^2) time (due to String immutability in
 *    'up.substring(1)' and 'p + ch') and O(N) recursion call stack depth.
 * ============================================================================
 */
public class _041_Q1_Subsequence {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. REMOVING 'a' USING STATIC StringBuilder (PRE VS. POST RECURSION)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Static StringBuilder Removal (Forward vs. Reverse) ---");
        String str = "bazzah";
        removal(str, 0);
        System.out.println("removal (pre-recursive -> forward):   " + newString);

        removal1(str, 0);
        System.out.println("removal1 (post-recursive -> reverse): " + newString1);

        // --------------------------------------------------------------------
        // 2. PROCESSED / UNPROCESSED (p, up) & RETURN-VALUE STRING SKIPPING
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Skip Character 'a' (p/up Argument vs. Return Value) ---");
        System.out.print("skip(p, up) void print:  ");
        skip("", str);
        System.out.println("skip(up) return String:  " + skip(str));

        // --------------------------------------------------------------------
        // 3. SKIPPING ENTIRE SUBSTRINGS ("apple" & "app" WHEN NOT "apple")
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Substring Skipping Output ---");
        System.out.println("skipApple(\"bacapplecdah\"):          " + skipApple("bacapplecdah"));
        System.out.println("skipAppNotApple(\"appisnotapple\"):   " + skipAppNotApple("appisnotapple"));

        // --------------------------------------------------------------------
        // 4. GENERATING ALL SUBSEQUENCES USING SAME (p, up) PATTERN (COUNTERPART)
        // --------------------------------------------------------------------
        // Demonstrates why the p/up pattern is foundational for Subsequence problems!
        System.out.println("\n--- 4. All Subsequences of \"abc\" (Counterpart Example) ---");
        System.out.println("Subsequences: " + subseqList("", "abc"));
    }

    /*
    Personal Approach Notes (Preserved):
    Approach:
    1. Pass the answer string in argument -> can be passed to future calls.
    2. Create the answer variable in function body / return upward -> use "new" or string concatenation.
    */

    // ------------------------------------------------------------------------
    // A. REMOVE ALL 'a's USING STATIC StringBuilder (FORWARD ORDER)
    // ------------------------------------------------------------------------
    // Ques: remove all the 'a's from string
    static StringBuilder newString = new StringBuilder();

    static void removal(String str, int index) {
        if (index == str.length()) {
            return;
        }
        if (str.charAt(index) != 'a') {
            newString.append(str.charAt(index));
        }
        removal(str, index + 1);
    }

    // ------------------------------------------------------------------------
    // B. REMOVE ALL 'a's ON STACK UNWIND (PRODUCES REVERSED RESULT: "hzzb")
    // ------------------------------------------------------------------------
    static StringBuilder newString1 = new StringBuilder();

    static void removal1(String str, int index) {
        if (index == str.length()) {
            return;
        }
        removal1(str, index + 1);
        if (str.charAt(index) != 'a') {
            newString1.append(str.charAt(index));
        }
    }

    // ------------------------------------------------------------------------
    // C. PROCESSED (p) & UNPROCESSED (up) ARGUMENT APPROACH
    // ------------------------------------------------------------------------
    static void skip(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if (ch == 'a') {
            skip(p, up.substring(1));
        } else {
            skip(p + ch, up.substring(1));
        }
    }

    // ------------------------------------------------------------------------
    // D. OVERLOADED skip(up): BUILDS & RETURNS ANSWER UP THE CALL STACK
    // ------------------------------------------------------------------------
    static String skip(String up) {
        if (up.isEmpty()) {
            return "";
        }

        char ch = up.charAt(0);

        if (ch == 'a') {
            return skip(up.substring(1));
        } else {
            return ch + skip(up.substring(1));
        }
    }

    // ------------------------------------------------------------------------
    // E. SKIP ENTIRE WORD ("apple") USING startsWith() & substring(5)
    // ------------------------------------------------------------------------
    // Skip the string
    static String skipApple(String up) {
        if (up.isEmpty()) {
            return "";
        }

        if (up.startsWith("apple")) {
            return skipApple(up.substring(5));
        } else {
            return up.charAt(0) + skipApple(up.substring(1));
        }
    }

    // ------------------------------------------------------------------------
    // F. CONDITIONAL SUBSTRING SKIP: SKIP "app" ONLY WHEN IT IS NOT "apple"
    // ------------------------------------------------------------------------
    static String skipAppNotApple(String up) {
        if (up.isEmpty()) {
            return "";
        }

        if (up.startsWith("app") && !up.startsWith("apple")) {
            return skipAppNotApple(up.substring(3));
        } else {
            return up.charAt(0) + skipAppNotApple(up.substring(1));
        }
    }

    // ------------------------------------------------------------------------
    // G. COUNTERPART EXAMPLE: ALL SUBSEQUENCES OF A STRING (INCLUDE / EXCLUDE)
    // ------------------------------------------------------------------------
    // For every character ch = up.charAt(0), branch into two recursive choices:
    //   1. Include 'ch' in processed string: subseqList(p + ch, up.substring(1))
    //   2. Exclude 'ch' from processed string: subseqList(p, up.substring(1))
    static ArrayList<String> subseqList(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);
        ArrayList<String> left = subseqList(p + ch, up.substring(1));
        ArrayList<String> right = subseqList(p, up.substring(1));

        left.addAll(right);
        return left;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'removal1' Prints "hzzb" Instead of "bzzh":
 *    Because 'newString1.append(...)' is placed AFTER the recursive call
 *    'removal1(str, index + 1)', characters are appended while the Call Stack
 *    unwinds from index 5 down to index 0—reversing the filtered string!
 *
 * 2. Substring Length Must Match the Skipped Word's Exact Length:
 *    - "apple" has 5 letters -> must call 'up.substring(5)'.
 *    - "app" has 3 letters   -> must call 'up.substring(3)'.
 *    - In the 'else' branch, only 1 character was kept -> advance by 'up.substring(1)'.
 *    Passing a wrong index to substring() either skips valid characters or
 *    throws StringIndexOutOfBoundsException.
 *
 * 3. Static StringBuilder State Persists Across Multiple Calls:
 *    Because 'newString' and 'newString1' are 'static', calling 'removal(...)'
 *    a second time in the same run will append onto the previous output unless
 *    cleared via 'newString.setLength(0)'. Passing 'p' in arguments ('skip(p, up)')
 *    avoids shared mutable state altogether.
 * ============================================================================
 */