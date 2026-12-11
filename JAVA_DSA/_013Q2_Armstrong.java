package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * ARMSTRONG (NARCISSISTIC) NUMBERS: SINGLE CHECK & FIRST N ARMSTRONG NUMBERS
 * ============================================================================
 * 1. Definition: An N-digit non-negative integer is an Armstrong number if the
 *    sum of its digits each raised to the power N equals the number itself.
 *    - 1-digit examples: 0, 1, 2, ..., 9 (e.g., 5^1 = 5)
 *    - 3-digit examples: 153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153 (also 370, 371, 407)
 *    - 4-digit examples: 1634, 8208, 9474
 * 2. Digit Extraction Pattern:
 *    - Extract rightmost digit : 'int last_digit = duplicate % 10;'
 *    - Drop rightmost digit    : 'duplicate = duplicate / 10;'
 * 3. ASCII Char-to-Digit Note (Preserved): Subtracting 48 (or '0') converts a
 *    numeric char ('0'..'9', ASCII 48..57) into its integer value (0..9).
 * 4. Time & Space Complexity: Checking a single number with D digits takes
 *    O(D) time and O(1) auxiliary space.
 * ============================================================================
 */
public class _013Q2_Armstrong {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CHECK WHETHER A GIVEN NUMBER IS AN ARMSTRONG NUMBER
        // --------------------------------------------------------------------
        // Armstrong number: n-digit number where sum of power of n on each digit is same as number.
        Scanner in = new Scanner(System.in);

        System.out.println("--- 1. Single Armstrong Number Check ---");
        System.out.print("Enter number to check Armstrong: ");
        Integer input1 = in.nextInt();
        isArmstrong(input1);

        // --------------------------------------------------------------------
        // 2. PRINT THE FIRST 'N' ARMSTRONG NUMBERS
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. First N Armstrong Numbers Output ---");
        System.out.print("First n Armstrong: ");
        int input2 = in.nextInt();
        Armstrong(input2);

        // --------------------------------------------------------------------
        // 3. REUSABLE BOOLEAN HELPER CHECK (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Reusable Boolean Check Output ---");
        System.out.println("Is 153 Armstrong?  " + checkArmstrong(153));
        System.out.println("Is 1634 Armstrong? " + checkArmstrong(1634));
        System.out.println("Is 123 Armstrong?  " + checkArmstrong(123));

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. PRINT FIRST N ARMSTRONG NUMBERS (STARTING FROM 0)
    // ------------------------------------------------------------------------
    // First n Armstrong numbers
    static void Armstrong(int n) {
        int count = 0;
        Integer val = 0;
        while (count < n) {
            int sum = 0;
            int duplicate = val;
            int length = val.toString().length();

            while (duplicate > 0) {
                int last_digit = duplicate % 10;
                last_digit = (int) Math.pow(last_digit, length);

                sum += last_digit;
                duplicate = duplicate / 10;
            }

            if (sum == val) {
                System.out.println(sum);
                count++;
            }
            val++;
        }
    }

    // ------------------------------------------------------------------------
    // B. CHECK IF A SINGLE NUMBER IS ARMSTRONG (VOID PRINT VERSION)
    // ------------------------------------------------------------------------
    static void isArmstrong(Integer num) {
        if (num == null || num < 0) {
            System.out.println("Not an Armstrong (must be non-negative)");
            return;
        }

        String n = num.toString();
        int length = n.length();

        /*
            Traditional ASCII subtraction approach (Preserved Note):
            int sum = 0;
            int base = 48; // ASCII code of character '0' is 48

            for (int i = 0; i < length; i++) {
                char d = n.charAt(i);
                int charDigit = d;

                int digit = (charDigit - base);

                sum += Math.pow(digit, length);
            }
        */

        int sum = 0;
        int dublicate = num;
        while (dublicate > 0) {
            int last_digit = dublicate % 10;
            last_digit = (int) Math.pow(last_digit, length);

            sum += last_digit;
            dublicate /= 10;
        }

        if (sum == num) {
            System.out.println("It is Armstrong");
        } else {
            System.out.println("Not a Armstrong");
        }
    }

    // ------------------------------------------------------------------------
    // C. REUSABLE BOOLEAN ARMSTRONG CHECK (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    // Returning boolean instead of printing directly lets you reuse this helper
    // in ranges (e.g., "all 3-digit Armstrong numbers") without duplicating code.
    static boolean checkArmstrong(int num) {
        if (num < 0) {
            return false;
        }
        int digits = (num == 0) ? 1 : (int) Math.log10(num) + 1;
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int rem = temp % 10;
            sum += (int) Math.pow(rem, digits);
            temp /= 10;
        }
        return sum == num;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Negative Numbers Are Never Armstrong Numbers:
 *    If a user enters a negative number (e.g., -153), 'num.toString().length()'
 *    counts the '-' sign (giving length = 4 instead of 3), and 'while (duplicate > 0)'
 *    skips the loop with sum = 0. Always reject 'num < 0' upfront.
 *
 * 2. Why Armstrong(n) Slows Down Dramatically for Large 'n' (e.g., n > 15):
 *    Armstrong numbers become extremely sparse as digits grow (there are only
 *    88 Armstrong numbers in all of base-10, and only 20 fit in a 32-bit int!).
 *    Asking for n = 25 will exceed Integer.MAX_VALUE and run an endless loop.
 *
 * 3. Math.pow(a, b) Returns 'double':
 *    Math.pow(last_digit, length) returns a floating-point 'double', which is
 *    why your explicit cast '(int) Math.pow(...)' is required when assigning
 *    back to 'int last_digit' (note that '+=' performs an implicit narrowing cast,
 *    which is why 'sum += Math.pow(...)' compiled in your commented loop).
 * ============================================================================
 */