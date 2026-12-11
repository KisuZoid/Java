package Java.JAVA_DSA;

/**
 * ============================================================================
 * VARIABLE SHADOWING IN JAVA: CLASS VARIABLES VS. LOCAL VARIABLES
 * ============================================================================
 * 1. Variable Shadowing: Occurs when a variable declared in an inner scope
 *    (such as a method, constructor, or block) shares the exact same name as
 *    a variable declared in an outer class scope.
 * 2. When Shadowing Begins: Shadowing starts immediately at the line where the
 *    inner variable is DECLARED (even before it is initialized!).
 * 3. Accessing the Shadowed Variable: Inside a static method, access the shadowed
 *    static variable using 'ClassName.varName' (e.g., _011_Shadowing.x). Inside
 *    a non-static method/constructor, access a shadowed instance field via 'this.varName'.
 * 4. Where Shadowing Does NOT Apply: You CANNOT shadow a local variable inside a
 *    nested block or loop within the same method—that triggers a compile error.
 * ============================================================================
 */
public class _011_Shadowing {

    // ------------------------------------------------------------------------
    // A. CLASS-LEVEL (STATIC) VARIABLES
    // ------------------------------------------------------------------------
    static int x = 10; // Class/static variable -> will be shadowed by local variable 'x' in main()
    static int y = 50; // Class/static variable -> will be shadowed by local variable 'y' in main()

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. ACCESSING CLASS VARIABLE BEFORE SHADOWING BEGINS
        // --------------------------------------------------------------------
        System.out.println("--- 1. Before Local Declaration ---");
        System.out.println(x); // 10 (refers to static class variable x)

        // --------------------------------------------------------------------
        // 2. SHADOWING 'x' WITH A LOCAL VARIABLE & ACCESSING BOTH
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Shadowing 'x' in main() ---");
        int x = 20; // Local variable -> shadows class variable x
        System.out.println(x); // 20 (refers to local variable x)

        // Counterpart: How to still access the shadowed static class variable 'x'
        System.out.println("Shadowed class variable via ClassName.x: " + _011_Shadowing.x); // 10

        // --------------------------------------------------------------------
        // 3. SCOPE OF SHADOWING (OTHER METHODS ARE UNAFFECTED)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Calling Separate Method ---");
        method(); // 10 (local 'x' in main() does not exist inside method())

        // --------------------------------------------------------------------
        // 4. DECLARATION VS. INITIALIZATION IN SHADOWING ('y')
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Declaration vs. Initialization Shadowing ---");
        int y; // Declare local y: shadowing begins right here at declaration!
        // System.out.println(y); // Error: variable y might not have been initialized -> y=50 is shadowed by local variable y, but local variable y is not initialized.

        y = 100; // Local y is now initialized
        System.out.println(y); // 100
        System.out.println("Original class variable y via ClassName.y: " + _011_Shadowing.y); // 50
    }

    // ------------------------------------------------------------------------
    // B. HELPER METHOD (SEES UNSHADOWED CLASS VARIABLE)
    // ------------------------------------------------------------------------
    static void method() {
        System.out.println(x); // 10
    }
}

/*
 * ============================================================================
 * PERSONAL VARIABLE SHADOWING NOTES (PRESERVED):
 * ============================================================================
 * Shadowing is a concept in programming where a variable declared within a
 * certain scope (like a method or block) has the same name as a variable
 * declared in an outer scope (like a class). The inner variable "shadows" the
 * outer variable, meaning that within the inner scope, references to that
 * variable name will refer to the inner variable rather than the outer one.
 * This can lead to confusion if not used carefully, as it may not be immediately
 * clear which variable is being referenced.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Shadowing Starts at Declaration, NOT Initialization:
 *    As shown with 'int y;', the moment you write 'int y;' inside main(), the
 *    class-level 'static int y = 50;' is hidden. Attempting to print 'y' before
 *    assigning 'y = 100;' does NOT fall back to 50—it causes a compilation error
 *    ("variable y might not have been initialized").
 *
 * 2. Static vs. Non-Static Terminology Note:
 *    In your top comment, 'static int x = 10;' is technically a class (static)
 *    variable rather than an instance variable (instance variables omit 'static').
 *    To access a shadowed static variable, use 'ClassName.x'; to access a shadowed
 *    non-static instance variable, use 'this.x'.
 *
 * 3. Local-on-Local Shadowing Is Illegal in Java:
 *    You can shadow a class field inside a method, and you can shadow a class
 *    field inside a loop/block, but you CANNOT declare two local variables with
 *    the same name in overlapping blocks of the same method.
 * ============================================================================
 */