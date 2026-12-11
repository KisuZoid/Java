package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * STRINGS IN JAVA: STRING POOL, IMMUTABILITY, == VS .equals() & PRINTSTREAM
 * ============================================================================
 * 1. String Class & Immutability: 'String' is a built-in reference class in
 *    'java.lang'. Once a String object is created in memory, its characters
 *    cannot be modified (immutability). Reassigning a variable (e.g., a = "Anand")
 *    points the Stack reference to a new String object rather than altering the old one.
 * 2. String Constant Pool (SCP): A special memory region inside the Heap where
 *    identical string literals share a single cached object to save memory
 *    (so 'a == b' is true for two literals with the same value).
 * 3. 'new String(...)': Explicitly allocates a brand-new String object on the
 *    regular Heap outside the String Pool, so 'a_new == b_new' is false even
 *    though 'a_new.equals(b_new)' is true.
 * 4. How System.out.println() Works: Overloaded for primitives, Strings, and
 *    Objects—for any Object 'x', it calls 'String.valueOf(x)' (which safely
 *    returns "null" if 'x == null', or calls 'x.toString()' otherwise).
 * ============================================================================
 */
public class _029_String {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. STRING LITERALS & STRING POOL COMPARISON (== VS. .equals())
        // --------------------------------------------------------------------
        System.out.println("--- 1. String Pool & Comparison Output ---");
        String name = "Kislay Anand";
        System.out.println(name);

        // Comparison of String
        String a = "Kislay";
        String b = "Kislay";
        System.out.println("a == b (same String Pool reference):      " + (a == b));
        System.out.println("a.equals(b) (same character content):    " + a.equals(b));
        System.out.println("a.charAt(0):                             " + a.charAt(0));

        // == : operator; checks whether both reference variables point to the exact same object in memory
        // a == b : False => a and b are pointing to different objects
        // a.equals(b) => only checks the value/content to see if 'a' is the same as 'b'

        // --------------------------------------------------------------------
        // 2. CREATING SEPARATE HEAP OBJECTS VIA 'new String(...)'
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Separate Heap Objects (new String) Output ---");
        // How to create different objects of same value:
        String a_new = new String("Kislay");
        String b_new = new String("Kislay");
        System.out.println("a_new == b_new (different Heap objects): " + (a_new == b_new));
        System.out.println("a_new.equals(b_new) (same content):      " + a_new.equals(b_new));
        System.out.println("a_new.charAt(0):                         " + a_new.charAt(0));

        // --------------------------------------------------------------------
        // 3. HOW System.out.println() HANDLES PRIMITIVES, WRAPPERS & ARRAYS
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. PrintStream.println() Overloads & Arrays Output ---");
        // Output primitive int
        System.out.println(56);
        // or
        @SuppressWarnings("removal")
        Integer num = new Integer(56); // -> use wrapper class to use object methods like .toString() (modern: Integer.valueOf(56))
        System.out.println(num.toString());

        System.out.println("Kislay");

        // Printing an int[] directly calls Object.toString() -> prints [I@hashcode
        System.out.println(new int[]{1, 2, 3, 4, 5});
        /*
            void java.io.PrintStream.println(Object x)
            Prints an Object and then terminates the line. This method calls at first
            String.valueOf(x) to get the printed object's string value, then behaves
            as though it invokes print(String) and then println().

            String java.util.Arrays.toString(int[] a)
            Returns a string representation of the contents of the specified array.
            The string representation consists of a list of the array's elements,
            enclosed in square brackets ("[]"). Adjacent elements are separated by
            the characters ", " (a comma followed by a space). Elements are converted
            to strings as by String.valueOf(int). Returns "null" if a is null.
        */

        System.out.println(Arrays.toString(new int[]{1, 2, 3, 4, 5}));
        /*
            String java.util.Arrays.toString(int[] a)
            Returns a string representation of the contents of the specified array.
            The string representation consists of a list of the array's elements,
            enclosed in square brackets ("[]"). Adjacent elements are separated by
            the characters ", " (a comma followed by a space). Elements are converted
            to strings as by String.valueOf(int). Returns "null" if a is null.
        */

        // Printing a null String safely prints "null" via String.valueOf(null)
        String nameNew = null;
        System.out.println(nameNew);

        // --------------------------------------------------------------------
        // 4. IMMUTABILITY & String.intern() (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. String Immutability & intern() Output ---");
        String original = "Java";
        original.concat(" DSA"); // Creates "Java DSA" on Heap, but 'original' is unchanged!
        System.out.println("After un-assigned concat(): " + original); // Still "Java"

        // intern() returns the canonical String Pool reference for a Heap String
        System.out.println("a == a_new.intern():        " + (a == a_new.intern())); // true
    }
}

/*
 * ============================================================================
 * PERSONAL INTERNAL MEMORY, STRING POOL & IMMUTABILITY NOTES (PRESERVED):
 * ============================================================================
 * How things work internally:
 *     Strings:
 *         String name = "Kislay Anand";
 *             String -> everything that starts with capital letter => class
 *                 String is a class.
 *                 name -> reference variable
 *                 "Kislay Anand" -> Object
 *                 String -> Data Type
 *
 *                 String a = "Kislay"
 *                 String b = "Kislay"
 *
 *                 Stack memory  Heap memory (if a, b point to different object Kislay)
 *                 a           ->  Kislay
 *                 b           ->  Kislay
 *             or (actual String Pool behavior for literals):
 *                 Stack memory  Heap memory (a, b point to same object Kislay)
 *                 a           ->  Kislay
 *                 b           ->  Kislay
 *
 *             Concepts:
 *                 String pool:
 *                     Separate memory structure inside heap.
 *                     Use case: all the similar values inside pool won't recreate.
 *
 *                     Stack memory  Heap memory (a, b point to same object Kislay)
 *                     a           ->  Kislay
 *                     b           ->  Kislay
 *
 *                     But as Strings are immutable => we can't modify the object.
 *
 *                 Immutability: Strings are immutable
 *
 *                 String a = "Kislay"
 *                 String b = "Kislay"
 *                 (both a and b are referring to the same object, and String is immutable)
 *
 *                 a = "Anand" -> now "a" refers to object "Anand" (while "b" still points to "Kislay")
 *
 *             // How to create different objects of same value:
 *                 String a_new = new String("Kislay");
 *                 String b_new = new String("Kislay");
 *
 *                 -> Creates these objects outside the string pool, directly in heap:
 *
 *                 Stack memory  Heap memory (a_new, b_new point to different objects Kislay)
 *                 a_new       ->  Kislay (Object 1)
 *                 b_new       ->  Kislay (Object 2)
 *
 *             // Although String is backed by a character array internally, in Java
 *             // we can't call a[0] --> rather use a.charAt(index)
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Always Use .equals() (Never ==) When Comparing String Values:
 *    Strings coming from Scanner ('in.next()'), substring(), or 'new String()'
 *    live outside the String Pool—so 's1 == "Kislay"' will evaluate to FALSE
 *    even when both hold the exact same letters! Always use 's1.equals("Kislay")'
 *    (or '"Kislay".equals(s1)' to avoid NullPointerException if s1 is null).
 *
 * 2. Calling Methods on a 'null' String Throws NullPointerException:
 *    While 'System.out.println(nameNew)' safely prints "null" (because
 *    String.valueOf(null) checks for null first), calling 'nameNew.length()' or
 *    'nameNew.charAt(0)' immediately crashes with NullPointerException.
 *
 * 3. 'new Integer(56)' Is Deprecated Since Java 9:
 *    The constructor 'new Integer(56)' triggers a compiler deprecation warning
 *    ("Integer(int) in Integer has been deprecated and marked for removal").
 *    Prefer autoboxing ('Integer num = 56;') or 'Integer.valueOf(56)' in modern Java.
 */