package Java.JAVA_DSA;

/**
 * ============================================================================
 * FUNCTIONS (METHODS) IN JAVA: STATIC VS. NON-STATIC, PARAMETERS & RETURN TYPES
 * ============================================================================
 * 1. Method / Function: A reusable block of code designed to perform a specific
 *    task, defined inside a class.
 * 2. Static Method: Belongs to the class itself; can be invoked directly inside
 *    'static main()' without creating an object instance.
 * 3. Non-Static (Instance) Method: Belongs to a specific object on the Heap;
 *    requires creating an instance via 'new' before calling it.
 * 4. Parameters & Return Types: Methods can accept input arguments and return
 *    computed results using the 'return' keyword (or 'void' if returning nothing).
 * ============================================================================
 */
public class _008_Function {

    /*
     * main() is the starting point of the program.
     * It is static because Java runs it without creating an instance of the class.
     */
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CALLING A STATIC METHOD (NO INSTANCE NEEDED)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Static Method Output ---");
        sum(); // Can also be called as _008_Function.sum();

        // --------------------------------------------------------------------
        // 2. CALLING A NON-STATIC METHOD (INSTANCE REQUIRED)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Non-Static Method Output ---");
        // Creating an instance (object) of the class
        _008_Function obj = new _008_Function();

        // Calling non-static method (instance REQUIRED)
        obj.subtract();

        // --------------------------------------------------------------------
        // 3. METHODS WITH PARAMETERS & RETURN VALUE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Parameterized & Return Value Output ---");
        int product = multiply(6, 7);
        System.out.println("Multiplication (returned value): " + product);
    }

    // ------------------------------------------------------------------------
    // A. STATIC METHOD (VOID)
    // ------------------------------------------------------------------------
    /*
     * Static Method:
     * - Belongs to the class
     * - Can be called without creating an instance
     */
    static void sum() {
        int a = 10;
        int b = 5;
        System.out.println("Sum: " + (a + b));
    }

    // ------------------------------------------------------------------------
    // B. NON-STATIC (INSTANCE) METHOD (VOID)
    // ------------------------------------------------------------------------
    /*
     * Non-Static Method:
     * - Belongs to an instance (object)
     * - Requires an instance to be called
     */
    void subtract() {
        int a = 10;
        int b = 5;
        System.out.println("Subtraction: " + (a - b));
    }

    // ------------------------------------------------------------------------
    // C. STATIC METHOD WITH PARAMETERS & RETURN TYPE (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    // Takes two int arguments (a, b) and returns their int product to the caller.
    static int multiply(int a, int b) {
        return a * b;
    }

    /*
     * ========================================================================
     * PERSONAL FUNCTION & STATIC VS. NON-STATIC NOTES (PRESERVED):
     * ========================================================================
     * FUNCTION SYNTAX:
     *
     * access_modifier returnType functionName() {
     *     // body
     *     return statement;
     * }
     *
     * ACCESS MODIFIERS:
     * - public    -> accessible from anywhere
     * - private   -> accessible only within the same class
     * - protected -> accessible within the package and subclasses
     * - default   -> accessible within the same package
     *
     * RETURN TYPE:
     * - void             -> returns nothing
     * - int, String, etc -> returns a value
     *
     * FUNCTION NAME:
     * - Should be meaningful
     * - Follow camelCase naming convention
     *
     * INSTANCE (OBJECT):
     * - An instance is a real object created from a class
     * - Created using the 'new' keyword
     *   Example:
     *       _008_Function obj = new _008_Function();
     * - Each instance has its own copy of non-static members
     *
     * STATIC KEYWORD:
     * - Static members belong to the class
     * - They can be accessed without creating an instance
     *   Example:
     *       static int x = 10;
     *
     * WHY STATIC METHODS CANNOT ACCESS NON-STATIC MEMBERS:
     * - Static methods run without any object
     * - Non-static members exist only inside an object
     * - Java does not know which object's data to use
     *
     * WHY NON-STATIC METHODS CAN ACCESS STATIC MEMBERS:
     * - Static members belong to the class
     * - The class exists before any object is created
     *
     * DIFFERENCE BETWEEN STATIC AND NON-STATIC METHODS:
     *
     * Static Method:
     * - Called using class name
     * - Instance not required
     * - Can access only static members directly
     *
     * Non-Static Method:
     * - Called using object reference
     * - Instance required
     * - Can access both static and non-static members
     * ========================================================================
     */
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Calling Non-Static Methods Directly Inside main():
 *    Writing 'subtract();' directly inside 'public static void main()' causes
 *    a compilation error: "non-static method subtract() cannot be referenced
 *    from a static context". Always create an object first (obj.subtract()).
 *
 * 2. Missing Return Statement & Unreachable Code:
 *    - A non-void method (e.g., 'int multiply(...)') MUST return a matching
 *      value on every possible execution path, or it will not compile.
 *    - Any code written immediately after a 'return;' statement inside the same
 *      block is unreachable and triggers a compilation error.
 *
 * 3. Nested Methods Are Forbidden in Java:
 *    You cannot define one method inside another method (e.g., defining sum()
 *    inside main()). All methods must be declared directly inside a class body.
 * ============================================================================
 */