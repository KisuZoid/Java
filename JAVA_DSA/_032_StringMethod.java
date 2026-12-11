package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * ESSENTIAL STRING METHODS IN JAVA & IMMUTABILITY BEHAVIOR
 * ============================================================================
 * 1. Immutability Rule: Every String method that appears to modify a String
 *    (toLowerCase(), strip(), replace(), substring()) NEVER changes the
 *    original String object—it returns a brand-new String object.
 * 2. Core Inspection & Conversion Methods:
 *    - toCharArray()      : Converts String into a new char[] array.
 *    - toLowerCase() / toUpperCase() : Returns new case-converted String.
 *    - indexOf(ch / str)  : Returns first matching index, or -1 if absent.
 *    - strip() vs trim()  : strip() (Java 11+) removes all Unicode whitespace;
 *                           trim() removes only ASCII control chars <= U+0020.
 *    - split(regex)       : Splits String around regex matches into String[].
 * 3. Additional Everyday DSA Methods (Counterpart):
 *    - substring(s, e)    : Extracts slice from index 's' (inclusive) to 'e' (exclusive).
 *    - contains(seq)      : Returns boolean true if substring exists.
 *    - replace(old, new)  : Replaces all matching characters/substrings.
 * ============================================================================
 */
public class _032_StringMethod {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. IMMUTABILITY & CORE STRING METHODS (YOUR EXAMPLES)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Core String Methods Output ---");
        String name = "Kislay Anand"; // --> Every time we perform any modification, it creates a new object and won't change "Kislay Anand"

        System.out.println("Original String:     " + name);
        System.out.println("toCharArray():       " + Arrays.toString(name.toCharArray())); // Converts this string to a new character array.
        System.out.println("toLowerCase():       " + name.toLowerCase());                   // Converts all of the characters in this String to lower case.
        System.out.println("Original unchanged:  " + name);                                 // Proves name is still "Kislay Anand"
        System.out.println("indexOf('K'):        " + name.indexOf('K'));                    // Returns the index within this string of the first occurrence of the specified character.

        System.out.println("strip():             \"" + "     Kislay    Anand     ".strip() + "\""); // Returns a string with all leading and trailing whitespace removed.
        System.out.println("split(\" \"):          " + Arrays.toString(name.split(" ")));   // Splits this string around matches of the given regular expression.

        // --------------------------------------------------------------------
        // 2. ADDITIONAL EVERYDAY DSA STRING METHODS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Substring, Replace, Contains & Blank Checks Output ---");
        System.out.println("substring(0, 6):     " + name.substring(0, 6));     // "Kislay" (index 0 to 5; end 6 is exclusive)
        System.out.println("contains(\"Anand\"):   " + name.contains("Anand"));   // true
        System.out.println("startsWith(\"Kis\"):   " + name.startsWith("Kis"));   // true
        System.out.println("replace('a', '@'):   " + name.replace('a', '@'));   // "Kisl@y An@nd"
        System.out.println("\"   \".isBlank():      " + "   ".isBlank());          // true (Java 11+: true if empty or only whitespace)
        System.out.println("\"   \".isEmpty():      " + "   ".isEmpty());          // false (length is 3)
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Ignoring Return Values Because Strings Are Immutable:
 *    Writing 'name.toLowerCase();' on a line by itself without assigning it
 *    ('name = name.toLowerCase();') has ZERO effect on 'name'—the newly created
 *    lowercase String is immediately discarded!
 *
 * 2. split() Takes a Regular Expression (Regex), Not a Plain Literal:
 *    Special regex characters like '.', '|', '?', '*', or '+' have special
 *    meanings in regex. Calling '"a.b.c".split(".")' returns an EMPTY array []
 *    because '.' matches every character in regex! Escape it with "\\."
 *    (e.g., '"a.b.c".split("\\.")') or use Pattern.quote(".").
 *
 * 3. strip() Does NOT Remove Internal Spaces:
 *    As shown in your example '"     Kislay    Anand     ".strip()', strip()
 *    only trims leading and trailing spaces—the spaces between "Kislay" and
 *    "Anand" remain intact. To collapse internal spaces, use 'replaceAll("\\s+", " ")'.
 *
 * 4. substring(start, end) Upper Bound Is Exclusive & Throws on Bad Indices:
 *    'end' is exclusive (returns characters from 'start' to 'end - 1'), and
 *    passing 'start < 0', 'end > length()', or 'start > end' throws
 *    StringIndexOutOfBoundsException at runtime.
 * ============================================================================
 */