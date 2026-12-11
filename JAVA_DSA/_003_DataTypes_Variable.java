package Java.JAVA_DSA;

/**
 * ============================================================================
 * VARIABLES, DATA TYPES, TYPE CASTING, MEMORY (STACK/HEAP) & WRAPPERS
 * ============================================================================
 * 1. Primitive Data Types (8 total): Store simple raw values directly in Stack
 *    memory (byte, short, int, long, float, double, char, boolean).
 * 2. Non-Primitive (Reference) Types: Store object references on the Stack that
 *    point to actual objects allocated in Heap memory (String, Arrays, Classes, Enums).
 * 3. Type Casting: Converting one data type to another—either automatically via
 *    Widening (smaller -> larger) or manually via Narrowing (larger -> smaller).
 * 4. Wrapper Classes: Object representations of the 8 primitives (e.g., Integer,
 *    Double) enabling primitives to be used in Collections and generics.
 * ============================================================================
 */
public class _003_DataTypes_Variable {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. VARIABLES: DECLARATION & ASSIGNMENT
        // --------------------------------------------------------------------
        int variable1, variable2; // Declare variables
        variable1 = 10;           // Assign value to variable1
        variable2 = 20;           // Assign value to variable2

        int variable3 = 30;       // Declare and assign value to variable3
        System.out.println("--- 1. Variables Output ---");
        System.out.println("Variable1: " + variable1 + ", Variable2: " + variable2 + ", Variable3: " + variable3);

        // --------------------------------------------------------------------
        // 2. PRIMITIVE DATA TYPES (8 BUILT-IN TYPES)
        // --------------------------------------------------------------------
        byte myByteNum = 100;        // Byte (1 byte: -128 to 127)
        short myShortNum = 1000;     // Short (2 bytes: -32,768 to 32,767)
        int myNum = 5;               // Integer (4 bytes: whole number)
        float myFloatNum = 5.99f;    // Floating point number (4 bytes, requires 'f' suffix)
        double myDoubleNum = 19.99;  // Double precision floating point number (8 bytes)
        long myLongNum = 150000L;    // Long integer (8 bytes, 'L' suffix recommended)
        char myLetter = 'D';         // Character (2 bytes, single Unicode character in single quotes)
        boolean myBool = true;       // Boolean (true or false)

        System.out.println("\n--- 2. Primitives Output ---");
        System.out.println("int: " + myNum + ", double: " + myDoubleNum + ", char: " + myLetter + ", boolean: " + myBool);

        // --------------------------------------------------------------------
        // 3. NON-PRIMITIVE (REFERENCE) DATA TYPES
        // --------------------------------------------------------------------
        String myText = "Hello";           // String
        int[] myArray = {1, 2, 3, 4};      // Array
        Student myStudent = new Student(); // Class Object
        Day today = Day.MONDAY;            // Enum

        System.out.println("\n--- 3. Non-Primitives Output ---");
        System.out.println("String: " + myText + ", Array[0]: " + myArray[0] + ", Enum: " + today);

        // --------------------------------------------------------------------
        // 4. TYPE CASTING (WIDENING VS. NARROWING)
        // --------------------------------------------------------------------
        // Implicit Casting (Widening): byte -> short -> char -> int -> long -> float -> double
        double castDouble = myNum;          // int -> double (automatic, no data loss)

        // Explicit Casting (Narrowing): double -> float -> long -> int -> char -> short -> byte
        int castInt = (int) myDoubleNum;    // double -> int (manual, truncates decimal .99 -> 19)

        System.out.println("\n--- 4. Type Casting Output ---");
        System.out.println("Widened (int 5 -> double): " + castDouble);
        System.out.println("Narrowed (double 19.99 -> int): " + castInt);

        // --------------------------------------------------------------------
        // 5. STACK AND HEAP MEMORY MODEL
        // --------------------------------------------------------------------
        // STACK MEMORY:
        // - Stores primitive variables
        // - Stores references (addresses) of non-primitive objects
        // - Memory allocation and deallocation is fast
        // - Works in LIFO (Last In First Out) manner
        // - Each thread has its own stack

        int a = 10;        // 'a' is stored directly in stack
        int b = 20;        // 'b' is stored directly in stack

        // HEAP MEMORY:
        // - Stores actual objects (non-primitive data)
        // - Memory is shared across threads
        // - Allocation and deallocation is slower than stack
        // - Garbage Collector removes unused objects

        String s1 = "Java";         // reference s1 in stack, "Java" object in heap (String Pool)
        int[] arr = {1, 2, 3};      // reference arr in stack, array object in heap
        Student s2 = new Student(); // reference s2 in stack, object in heap

        // Stack vs Heap Reference Diagram:
        // s1  -----> "Java"         (Heap)
        // arr -----> {1, 2, 3}      (Heap)
        // s2  -----> Student object (Heap)

        // --------------------------------------------------------------------
        // 6. WRAPPER CLASSES (AUTOBOXING & UNBOXING)
        // --------------------------------------------------------------------
        // Gives the ability to use primitive types as objects (Autoboxing).
        Byte myByte = myByteNum;
        Short myShort = myShortNum;
        Integer myInteger = myNum;
        Float myFloat = myFloatNum;
        Double myDouble = myDoubleNum;
        Long myLong = myLongNum;
        Character myCharacter = myLetter;
        Boolean myBoolean = myBool;
        String myString = myText; // Already a non-primitive class

        // Counterpart: Unboxing (converting Wrapper object back to primitive)
        int unboxedInt = myInteger;
        System.out.println("\n--- 5. Wrapper Classes Output ---");
        System.out.println("Autoboxed Integer: " + myInteger + ", Unboxed int: " + unboxedInt);
    }
}

// ----------------------------------------------------------------------------
// A. SUPPORTING NON-PRIMITIVE CLASS
// ----------------------------------------------------------------------------
// Top-level package-private class used to demonstrate object reference allocation.
class Student {
    // Empty class for example
}

// ----------------------------------------------------------------------------
// B. SUPPORTING ENUM TYPE
// ----------------------------------------------------------------------------
// Special data type representing a fixed set of constants.
enum Day {
    MONDAY, TUESDAY, WEDNESDAY
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Missing 'f' or 'L' Suffixes:
 *    - Decimal literals default to 'double'. Writing 'float f = 5.99;' causes a
 *      compilation error (incompatible types: possible lossy conversion from double
 *      to float). Always append 'f' (5.99f).
 *    - Whole numbers default to 'int'. Append 'L' (15000000000L) when exceeding
 *      the int limit (~2.14 billion).
 *
 * 2. Narrowing Cast Truncation & Overflow:
 *    - Casting (int) 19.99 truncates the decimal (becomes 19, does NOT round to 20).
 *    - Casting a large int into a byte (e.g., (byte) 130) wraps around due to
 *      integer overflow (-126).
 *
 * 3. Wrapper NullPointerException on Unboxing:
 *    - Primitives cannot hold 'null', whereas Wrapper classes can (e.g., Integer x = null;).
 *      Unboxing a null wrapper into a primitive (int y = x;) throws a
 *      NullPointerException at runtime.
 * ============================================================================
 */