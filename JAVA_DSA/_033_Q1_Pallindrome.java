package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * PALINDROME STRING CHECK: TWO-POINTER MIRROR INDEXING & STRINGBUILDER
 * ============================================================================
 * 1. Palindrome Definition: A String that reads the exact same forward and
 *    backward (e.g., "madam", "racecar", "abccba", "a", or "").
 * 2. Two-Pointer Mirror Approach (Optimal O(1) Auxiliary Space):
 *    - Normalize case via 'str = str.toLowerCase()' so "Madam" matches "madam".
 *    - Compare symmetric characters from both ends moving inward toward the
 *      middle: left index 'i' vs. right index 'str.length() - 1 - i'.
 *    - If any pair differs ('start != end'), immediately return 'false'.
 *    - Time Complexity : O(N) (checks N / 2 character pairs).
 *    - Auxiliary Space : O(1) extra algorithm memory (beyond lowercased String).
 * 3. StringBuilder Reverse Approach (Counterpart):
 *    - Reverses the String via 'new StringBuilder(str).reverse().toString()'
 *      and compares with '.equals(str)' in O(N) time and O(N) space.
 * ============================================================================
 */
public class _033_Q1_Pallindrome {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. TWO-POINTER PALINDROME CHECK FROM USER INPUT (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Two-Pointer Palindrome Check Output ---");
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a word to check palindrome: ");
        String word = in.next();

        System.out.println("Is \"" + word + "\" a palindrome? " + isPallindrome(word));

        // --------------------------------------------------------------------
        // 2. STRINGBUILDER REVERSE & SENTENCE PALINDROME (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. StringBuilder & Alphanumeric Palindrome Counterpart ---");
        System.out.println("StringBuilder check (\"RaceCar\"): " + isPalindromeBuilder("RaceCar"));
        System.out.println("Phrase check (\"A man, a plan, a canal: Panama\"): "
                + isPhrasePalindrome("A man, a plan, a canal: Panama"));

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. TWO-POINTER MIRROR INDEX PALINDROME CHECK -> O(N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    static boolean isPallindrome(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }

        str = str.toLowerCase();
        for (int i = 0; i <= str.length() / 2; i++) {
            char start = str.charAt(i);
            char end = str.charAt(str.length() - 1 - i);

            if (start != end) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART 1: STRINGBUILDER REVERSE CHECK -> O(N) TIME, O(N) SPACE
    // ------------------------------------------------------------------------
    static boolean isPalindromeBuilder(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        String normalized = str.toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();
        return normalized.equals(reversed);
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART 2: LEETCODE 125 VALID PALINDROME (IGNORES SPACES/SYMBOLS)
    // ------------------------------------------------------------------------
    static boolean isPhrasePalindrome(String s) {
        if (s == null || s.isEmpty()) {
            return true;
        }
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            char lChar = s.charAt(left);
            char rChar = s.charAt(right);

            if (!Character.isLetterOrDigit(lChar)) {
                left++;
            } else if (!Character.isLetterOrDigit(rChar)) {
                right--;
            } else {
                if (Character.toLowerCase(lChar) != Character.toLowerCase(rChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}

/*
 * ============================================================================
 * PERSONAL ALTERNATIVE DRAFT CODE (PRESERVED):
 * ============================================================================
 * // or
 *
 * // public static void main(String[] args) {
 * //     Scanner in = new Scanner(System.in);
 * //     String word = in.next().toLowerCase();
 * //     char[] ch = word.toCharArray();
 * //
 * //     for (int i = 0; i < ch.length/2 + 1; i++){
 * //         if (i < ch.length -1 -i){
 * //             if (ch[i] == ch[ch.length -1 - i]){continue;}
 * //             else {
 * //                 System.out.println("Not Pallindrome");
 * //                 break;
 * //             }
 * //         }
 * //         System.out.println("Is Pallindrome");
 * //     }
 * //
 * //     in.close();
 * // }
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Check 'str == null' BEFORE 'str.length() == 0':
 *    In 'if (str == null || str.length() == 0)', Java's short-circuit OR ('||')
 *    safely returns 'true' when 'str' is null. Reversing the order to
 *    'str.length() == 0 || str == null' would throw NullPointerException!
 *
 * 2. Why Your Final Helper Method Beats Printing Inside the Loop:
 *    In your commented draft at the bottom, for an odd-length palindrome like
 *    "aba" (length 3), when 'i = 1', 'i < ch.length - 1 - i' (1 < 1) becomes
 *    false and prints "Is Pallindrome", and for an even-length palindrome like
 *    "abba" (length 4), at 'i = 2' (2 < 1 is false) it also reaches the print
 *    statement—but using a boolean helper method ('return false' on mismatch,
 *    'return true' after the loop) is much cleaner and avoids fragile index math.
 *
 * 3. Scanner.next() vs. Scanner.nextLine() for Multi-Word Palindromes:
 *    'in.next()' stops at the first space, so typing "nurses run" only checks
 *    "nurses". Use 'in.nextLine()' when testing phrases with spaces.
 * ============================================================================
 */