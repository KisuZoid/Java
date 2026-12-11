package Java.JAVA_DSA;

// Q. Check if the given character/string starts with upper case or lower case.

import java.util.Scanner;

/**
 * ============================================================================
 * CHARACTER CASE CHECK IN JAVA: ASCII RANGE COMPARISON & Character UTILITIES
 * ============================================================================
 * 1. Reading a Single Character with Scanner:
 *    Scanner has no built-in 'nextChar()' method. The standard idiom is
 *    'in.next().trim().charAt(0)', which reads the next token, strips any
 *    leading/trailing whitespace with 'trim()', and extracts index 0.
 * 2. ASCII / Unicode Range Check:
 *    In Java, 'char' is an unsigned 16-bit integer (0 to 65,535) storing the
 *    character's Unicode/ASCII code point:
 *      - 'a' to 'z' -> ASCII 97 to 122 (Lowercase)
 *      - 'A' to 'Z' -> ASCII 65 to 90  (Uppercase)
 *      - '0' to '9' -> ASCII 48 to 57  (Digits)
 * 3. Built-in Character Class Methods (Counterpart):
 *    Java's 'Character.isLowerCase(ch)' and 'Character.isUpperCase(ch)' also
 *    support international/Unicode letters beyond basic English ASCII.
 * ============================================================================
 */
public class _007Q4_CaseCheck {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. READING FIRST CHARACTER & CHECKING LOWERCASE VS. UPPERCASE
        // --------------------------------------------------------------------
        System.out.println("--- 1. Basic Case Check Output ---");
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a word or character: ");
        char ch = in.next().trim().charAt(0); // trim() -> removes left and right extra spaces, then charAt(0) gets the first character

        if (ch >= 'a' && ch <= 'z') { // 'char' compares the ASCII value of this character from 'a' (97) to 'z' (122)
            System.out.println("LowerCase");
        } else {
            System.out.println("upperCase");
        }

        // --------------------------------------------------------------------
        // 2. COMPLETE CASE CHECK WITH NON-ALPHABET GUARD (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Complete Case & Symbol Check Output ---");
        checkCharacterCase(ch);
        checkCharacterCase('7');
        checkCharacterCase('@');

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. COMPLETE CASE CHECKER (DISTINGUISHES UPPER, LOWER, DIGIT & SYMBOL)
    // ------------------------------------------------------------------------
    static void checkCharacterCase(char c) {
        if (c >= 'a' && c <= 'z') {
            System.out.println("'" + c + "' -> LowerCase (ASCII: " + (int) c + ")");
        } else if (c >= 'A' && c <= 'Z') {
            System.out.println("'" + c + "' -> UpperCase (ASCII: " + (int) c + ")");
        } else if (c >= '0' && c <= '9') {
            System.out.println("'" + c + "' -> Digit (Not an alphabet letter)");
        } else {
            System.out.println("'" + c + "' -> Special Character / Symbol");
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Digits & Symbols Fall Into the 'else' Branch:
 *    In an 'if (ch >= 'a' && ch <= 'z') ... else ...' structure, entering a
 *    digit ('5') or symbol ('#') is not between 'a' and 'z', so it falls into
 *    the 'else' block and prints "upperCase". Use 'else if (ch >= 'A' && ch <= 'Z')'
 *    when non-letter inputs are possible.
 *
 * 2. Use Logical AND (&&), Never Logical OR (||):
 *    Writing 'if (ch >= 'a' || ch <= 'z')' is ALWAYS true for every character
 *    in Unicode because every number is either >= 97 or <= 122!
 *
 * 3. Single Quotes ('a') vs. Double Quotes ("a"):
 *    - 'a' is a primitive 'char' (can be compared with >= and <=).
 *    - "a" is a 'String' object (relational operators >= and <= will not compile).
 *
 * 4. in.next() vs. in.nextLine() Before trim():
 *    'in.next()' already stops at whitespace, so 'in.nextLine().trim().charAt(0)'
 *    is even safer if the user enters leading spaces before typing a character
 *    (and guard against empty input with '!str.isEmpty()' so charAt(0) never throws
 *    StringIndexOutOfBoundsException).
 * ============================================================================
 */