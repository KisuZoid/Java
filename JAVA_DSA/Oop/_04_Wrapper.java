package Java.JAVA_DSA;

/**
 * ============================================================================
 * WRAPPER CLASSES, PASS-BY-VALUE, IMMUTABILITY & THE 'final' KEYWORD IN JAVA
 * ============================================================================
 * 1. Wrapper Classes (Autoboxing & Unboxing): Convert primitive data types
 * (like int) into Heap objects (like Integer) so they can be used in
 * Collections (e.g., ArrayList<Integer>) and expose utility methods.
 * 2. Java is Strictly Pass-by-Value:
 * - For primitives (int), a copy of the actual value is passed.
 * - For objects (Integer), a copy of the reference address is passed.
 * Reassigning the parameter inside a method (a = b) only changes the
 * local reference copy, leaving the caller's reference untouched.
 * 3. Immutability of Wrapper Classes: Built-in wrappers (Integer, Double,
 * String, etc.) are 'final' and immutable—their internal value cannot be
 * mutated once created.
 * 4. The 'final' Keyword (Variables, References, Methods & Classes):
 * - 'final' primitive: Value cannot be reassigned (constant).
 * - 'final' reference variable: Reference address cannot be reassigned to
 * another object, though non-final internal fields can still be modified.
 * - 'final' class: Prevents any other class from inheriting/extending it.
 * 5. Time & Space Complexity:
 * - Autoboxing / Swap / Final Field Access: O(1) Time | O(1) Auxiliary Space.
 * ============================================================================
 */
public class _04_Wrapper {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. PRIMITIVES VS. WRAPPER OBJECTS (AUTOBOXING)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Primitives vs. Wrapper Objects ---");
        int a = 10;
        Integer num = 45; // making primitive datatype to object, now we can use too many function using
                          // num.<funcName>
        // if we pass object then reference value of object will be passed coz "java is
        // pass by value" not pass by reference.
        System.out.println("Primitive int a: " + a);
        System.out.println("Wrapper Integer num: " + num + " (e.g., num.toString(): " + num.toString() + ")");

        // --------------------------------------------------------------------
        // 2. PASS-BY-VALUE WITH PRIMITIVE TYPES (swap(int, int))
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Swap Attempt with Primitives (int) ---");
        int x = 10;
        int y = 20;
        swap(x, y);
        System.out.println("After swap(int, int) -> x = " + x + ", y = " + y + " (Unchanged in main)");

        // --------------------------------------------------------------------
        // 3. PASS-BY-VALUE WITH IMMUTABLE WRAPPERS (swap(Integer, Integer))
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Swap Attempt with Wrapper Objects (Integer) ---");
        Integer objA = 100;
        Integer objB = 200;
        swap(objA, objB);
        System.out.println(
                "After swap(Integer, Integer) -> objA = " + objA + ", objB = " + objB + " (Unchanged in main)");

        // --------------------------------------------------------------------
        // 4. COUNTERPART EXAMPLE: MUTATING STATE VIA CUSTOM MUTABLE WRAPPER
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Counterpart: Actual Swap via Custom Mutable Wrapper ---");
        MutableInt mA = new MutableInt(100);
        MutableInt mB = new MutableInt(200);
        swapMutable(mA, mB);
        System.out.println("After swapMutable -> mA.value = " + mA.value + ", mB.value = " + mB.value
                + " (Swapped via shared object field!)");

        // --------------------------------------------------------------------
        // 5. THE 'final' KEYWORD: PRIMITIVES, FIELDS, REFERENCES & CLASSES
        // --------------------------------------------------------------------
        System.out.println("\n--- 5. The 'final' Keyword (Primitives, References & Classes) ---");
        final int b = 5;
        // b = 10 -> not allowed, for primitive, final makes sure that the value is
        // immutable
        System.out.println("final primitive b: " + b);

        Final_A kislay = new Final_A();
        // FIX: Commented out 'kislay.num = 5;' because 'num' is declared 'final' in
        // Final_A,
        // which causes a compile-time error ("cannot assign a value to final variable
        // num").
        // kislay.num = 5; // not allowed as we have used final with "int"
        kislay.name = "Kislay"; // Allowed: 'name' is not final
        System.out.println("Final_A -> final num: " + kislay.num + ", mutable name: " + kislay.name);

        // Counterpart: 'final' on an object reference variable
        final Final_B objFinal = new Final_B();
        objFinal.name = "Updated Name"; // Allowed: mutating non-final internal state of a final reference
        // objFinal = new Final_B(); // Compile-time error: cannot reassign a 'final'
        // reference to a new object
        System.out
                .println("final reference Final_B -> final num: " + objFinal.num + ", mutated name: " + objFinal.name);

        // --------------------------------------------------------------------
        // 6. GARBAGE COLLECTION & FINALIZER (finalize() vs. AutoCloseable)
        // --------------------------------------------------------------------
        System.out.println("\n--- 6. Garbage Collection & Finalizer ---");
        // Creating multiple unreferenced objects in a loop so Heap fills up
        // and triggers Garbage Collection (GC) on orphaned objects.
        GarbageDemo obj;
        for (int i = 0; i < 100000; i++) {
            obj = new GarbageDemo("TempObject-" + i);
        }
        obj = null; // Explicitly nullify the last reference so it becomes eligible for GC
        System.gc(); // Suggests JVM to run Garbage Collector (not guaranteed immediately)
        System.out.println("Requested Garbage Collection via System.gc().");

        // Modern Counterpart: Deterministic cleanup using try-with-resources
        // (AutoCloseable)
        try (ModernResource res = new ModernResource("DatabaseConnection")) {
            res.use();
        }
    }

    // ========================================================================
    // A. PRIMITIVE SWAP ATTEMPT: swap(int a, int b)
    // Receives copies of primitive values; swaps only local stack variables.
    // Time: O(1) | Space: O(1)
    // ========================================================================
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

        // value swap within this swap scope but not passed to main function as int is
        // primitive data type
    }

    // ========================================================================
    // B. WRAPPER SWAP ATTEMPT: swap(Integer a, Integer b)
    // Receives copies of object references; reassigning local references
    // does not affect caller references, and Integer's internal value is final.
    // Time: O(1) | Space: O(1)
    // ========================================================================
    static void swap(Integer a, Integer b) {
        Integer temp = a;
        a = b;
        b = temp;

        // Still, value swap within this swap scope but not passed to main function as
        // Integer is final class function.
    }

    // ========================================================================
    // C. COUNTERPART HELPER: swapMutable(MutableInt a, MutableInt b)
    // Demonstrates how mutating a field inside a shared Heap object persists
    // back in main(), even though Java passes the object reference by value.
    // Time: O(1) | Space: O(1)
    // ========================================================================
    static void swapMutable(MutableInt a, MutableInt b) {
        int temp = a.value;
        a.value = b.value;
        b.value = temp;
    }
}

// ============================================================================
// D. SUPPORTING CLASS: MutableInt
// A simple mutable wrapper used to contrast with Java's immutable Integer.
// Time: O(1) | Space: O(1)
// ============================================================================
class MutableInt {
    int value;

    MutableInt(int value) {
        this.value = value;
    }
}

// ============================================================================
// E. SUPPORTING CLASS: Final_A
// Demonstrates a 'final' instance field ('num') alongside a mutable field.
// Time: O(1) | Space: O(1)
// ============================================================================
class Final_A {
    final int num = 10;
    String name;
}

// ============================================================================
// F. SUPPORTING CLASS: Final_B
// Demonstrates a 'final' class (cannot be subclassed/extended) with a 'final'
// instance field.
// Time: O(1) | Space: O(1)
// ============================================================================
final class Final_B {
    final int num = 10;
    String name;
}

// ============================================================================
// G. SUPPORTING CLASS: GarbageDemo
// Demonstrates legacy finalize() hook invoked by Garbage Collector when an
// object becomes unreachable (eligible for GC).
// Time: O(1) | Space: O(1)
// ============================================================================
class GarbageDemo {
    String name;

    GarbageDemo(String name) {
        this.name = name;
    }

    // Legacy Finalizer: Called by GC before reclaiming memory (deprecated in Java
    // 9+)
    @SuppressWarnings("removal")
    @Override
    protected void finalize() throws Throwable {
        // Printed only when JVM actually runs GC on an unreachable instance
        System.out.println("Object destroyed by Garbage Collector: " + this.name);
        super.finalize();
    }
}

// ============================================================================
// H. COUNTERPART CLASS: ModernResource (AutoCloseable)
// Modern replacement for finalize() providing guaranteed, immediate cleanup
// via try-with-resources instead of waiting for unpredictable GC.
// Time: O(1) | Space: O(1)
// ============================================================================
class ModernResource implements AutoCloseable {
    String resourceName;

    ModernResource(String resourceName) {
        this.resourceName = resourceName;
        System.out.println("Opened resource: " + resourceName);
    }

    void use() {
        System.out.println("Using resource: " + resourceName);
    }

    @Override
    public void close() {
        System.out.println("Deterministically closed resource: " + resourceName);
    }
}
/*
 * •
 * ============================================================================
 * • CAUTION / COMMON PITFALLS:
 * •
 * ============================================================================
 * •
 * 1. Reassigning a 'final' Field (Compilation Fix Applied): In Section 5,
 * • 'kislay.num = 5;' was commented out because 'num' is marked 'final' inside
 * • 'Final_A'. Any 'final' instance variable must be initialized at declaration
 * • or inside every constructor, and can never be modified afterward.
 * •
 * 2. 'final' Reference != Immutable Object: Declaring 'final Final_B obj = new
 * Final_B();'
 * • only locks the reference pointer (you cannot do 'obj = new Final_B();').
 * • You CAN still modify non-final fields inside that object ('obj.name =
 * "..."').
 * •
 * 3. 'final' vs. 'finally' vs. 'finalize()': A classic Java interview trap!
 * •
 * • 'final': Keyword for constants, non-overridable methods, and
 * non-inheritable classes.
 * •
 * • 'finally': Block after try-catch that always executes (regardless of
 * exceptions).
 * •
 * • 'finalize()': Deprecated Object method invoked by GC before object
 * destruction.
 * •
 * 4. Unpredictable Garbage Collection & Deprecated finalize(): Calling
 * 'System.gc()'
 * • is only a hint to the JVM—it does NOT guarantee immediate execution, and
 * • 'finalize()' may never run before the program exits. Never rely on
 * 'finalize()'
 * • to close files or DB connections; always use 'AutoCloseable' +
 * try-with-resources.
 * •
 * 5. Integer Caching Trap (-128 to 127): Java caches Integer objects in the
 * • range [-128, 127]. Comparing 'Integer a = 100, b = 100; a == b' returns
 * • true, whereas 'Integer c = 200, d = 200; c == d' returns false! Always
 * • use '.equals()' instead of '==' when comparing Wrapper objects.
 * •
 * 6. NullPointerException During Unboxing: If an Integer reference is 'null'
 * • and gets auto-unboxed to a primitive 'int' (e.g., 'Integer x = null; int y
 * = x;'),
 * • Java throws a NullPointerException at runtime.
 * •
 * ============================================================================
 */
