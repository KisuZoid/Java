package Java.JAVA_DSA;

/**
 * ============================================================================
 * STRING CONCATENATION PERFORMANCE VS. MUTABLE StringBuilder
 * ============================================================================
 * 1. Why String Concatenation in a Loop Is O(N^2):
 *    Because 'String' is immutable, 'series = series + ch' cannot modify the
 *    existing String. On step 'i', it allocates a brand-new String object of
 *    length 'i + 1' and copies all 'i' previous characters over:
 *      Total characters copied = 1 + 2 + 3 + ... + N = N(N + 1) / 2 -> O(N^2) time!
 *    It also leaves N - 1 dereferenced String objects on the Heap for Garbage Collection.
 * 2. StringBuilder (java.lang.StringBuilder) -> O(N) Amortized Time:
 *    Backed by a mutable internal character array (byte[]/char[]) that expands
 *    dynamically (similar to ArrayList). Calling 'builder.append(ch)' mutates
 *    the same buffer in-place without allocating a new object on every step.
 * 3. Useful StringBuilder Methods:
 *    - append(x)        : Appends data to the end in O(1) amortized time
 *    - deleteCharAt(i)  : Removes character at index 'i'
 *    - insert(i, str)   : Inserts text at index 'i'
 *    - replace(s, e, x) : Replaces substring [s, e) with 'x'
 *    - reverse()        : Reverses the sequence in-place in O(N) time
 *    - toString()       : Converts the final buffer back into an immutable String
 * ============================================================================
 */
public class _031_StringPerformace {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. IMMUTABLE STRING CONCATENATION IN A LOOP -> O(N^2) TIME & MEMORY WASTE
        // --------------------------------------------------------------------
        System.out.println("--- 1. Immutable String Loop Concatenation (O(N^2)) ---");
        String series = "";
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            series = series + ch; // series += ch
        }

        System.out.println("String result:        " + series);

        // For each loop iteration, copying the previous string and adding a new character ->
        // creates a new object each time because String is immutable.
        /*
            Objects created on Heap:
            "a", "ab", "abc", "abcd", "abcde", ..., "abcdefghijklmnopqrstuvwxyz"
            --> A new object is created every time rather than modifying the previous
                string because String is immutable.

            => Causes heavy memory wastage, and all intermediate 'series' objects
               become dereferenced (nothing points to them -> eligible for GC).

            Time complexity: O(N^2)  [1 + 2 + ... + N = N(N+1)/2 operations]
        */

        // --------------------------------------------------------------------
        // 2. MUTABLE StringBuilder IN A LOOP -> O(N) TIME & IN-PLACE MUTATION
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Mutable StringBuilder Append, Delete & Reverse (O(N)) ---");
        // Solution: Use a data type that won't create a new object on each step,
        // rather modifies the existing object => StringBuilder() --> mutable

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            builder.append(ch); // Appends the specified character to this Appendable.
        }
        System.out.println("StringBuilder result: " + builder.toString()); // Returns a String containing the characters in this sequence in the same order.

        System.out.println("After deleteCharAt(0):" + builder.deleteCharAt(0)); // Removes the char at the specified position in this sequence ('a' removed).
        System.out.println("After reverse():      " + builder.reverse());       // Reverses the character sequence in-place!

        // --------------------------------------------------------------------
        // 3. ADDITIONAL StringBuilder MUTATORS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Insert, Replace & SetCharAt Counterpart ---");
        StringBuilder sb = new StringBuilder("Hello World");
        sb.insert(5, " Java");       // "Hello Java World"
        sb.replace(0, 5, "Hi");      // "Hi Java World"
        sb.setCharAt(3, 'j');        // "Hi java World"
        System.out.println("Mutated StringBuilder: " + sb);
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. StringBuilder Does NOT Override .equals() for Content Comparison:
 *    Unlike 'String', calling 'sb1.equals(sb2)' checks REFERENCE equality (same
 *    as '=='), NOT whether their characters match! To compare the text of two
 *    StringBuilders, convert them first: 'sb1.toString().equals(sb2.toString())'.
 *
 * 2. StringBuilder Methods Mutate In-Place (Even Without Reassignment):
 *    Calling 'builder.reverse()' or 'builder.deleteCharAt(0)' directly modifies
 *    'builder' itself (and also returns 'this' for method chaining). If you need
 *    to preserve the original text (e.g., for a Palindrome check), copy it via
 *    'String original = builder.toString();' BEFORE calling 'builder.reverse()'.
 *
 * 3. StringBuilder vs. StringBuffer:
 *    - 'StringBuilder' is faster (non-synchronized) and should be your default
 *      choice in single-threaded programs and DSA problems.
 *    - 'StringBuffer' has identical methods but is thread-safe (synchronized),
 *      making it slightly slower due to locking overhead.
 * ============================================================================
 */