/**
 * ============================================================================
 * JAVA OOP BASICS: CLASSES, OBJECTS & MEMORY ALLOCATION
 * ============================================================================
 * 1. Class: A logical construct (blueprint) grouping properties and functions.
 *           It does not occupy memory on its own.
 * 2. Object: A physical instance of a class. It occupies actual space in
 *            memory (Heap) and holds real data.
 * 3. 'new' keyword: Dynamically allocates memory at runtime and returns a
 *                   reference to the newly created object.
 * 4. Dot (.) operator: Links a reference variable to its instance variables
 *                      or methods (e.g., student1.rno).
 * ============================================================================
 */
public class _01_Intro {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. ARRAYS: PRIMITIVES VS. CUSTOM OBJECTS
        // --------------------------------------------------------------------
        int[] roll = new int[5];            // Stores 5 primitive integers
        String[] name = new String[5];      // Stores 5 String references

        // Array of custom objects: {roll no, name, marks}
        // NOTE: This creates 5 'null' reference slots, NOT 5 actual Student objects.
        Student[] students = new Student[5];


        // --------------------------------------------------------------------
        // 2. OBJECT DECLARATION & MEMORY ALLOCATION (TWO-STEP)
        // --------------------------------------------------------------------
        // All objects in Java must be dynamically allocated at runtime.
        Student student1;                   // Compile-time: Declares reference on Stack (null)
        student1 = new Student();           // Runtime: Allocates memory on Heap & returns reference


        // --------------------------------------------------------------------
        // 3. STATIC NESTED CLASS & INSTANCE VARIABLES
        // --------------------------------------------------------------------
        Student kislay = new Student();

        // Accessing and assigning instance variables using the dot (.) operator
        kislay.rno = 16;
        kislay.name = "Kislay Anand";
        kislay.marks = 77.2;

        System.out.println("--- 1. Static Nested Class Output ---");
        System.out.println("Roll No : " + kislay.rno);
        System.out.println("Marks   : " + kislay.marks);
        System.out.println("Name    : " + kislay.name);


        // --------------------------------------------------------------------
        // 4. NON-STATIC INNER CLASS (MEMBER INNER CLASS)
        // --------------------------------------------------------------------
        // Because 'Student_inner' is NOT static, it belongs to an instance of '_01_Intro'.
        // Step A: Create an object of the outer class first.
        _01_Intro outerObj = new _01_Intro();

        // Step B: Use the outer object to create the inner class object.
        Student_inner kislayInner = outerObj.new Student_inner();
        // (One-line alternative: Student_inner kislayInner = new _01_Intro().new Student_inner();)

        kislayInner.rno = 16;
        kislayInner.name = "Kislay (Inner)";
        kislayInner.marks = 77.2;

        System.out.println("\n--- 2. Non-Static Inner Class Output ---");
        System.out.println("Name    : " + kislayInner.name);


        // --------------------------------------------------------------------
        // 5. TOP-LEVEL (OUTSIDE) CLASS
        // --------------------------------------------------------------------
        Student_outside kislayOutside = new Student_outside();
        kislayOutside.name = "Kislay (Outside)";
        kislayOutside.rno = 16;
        kislayOutside.marks = 77.2;

        System.out.println("\n--- 3. Outside Class Output ---");
        System.out.println("Name    : " + kislayOutside.name);
    }


    // ------------------------------------------------------------------------
    // A. STATIC NESTED CLASS
    // ------------------------------------------------------------------------
    // Tied to the class '_01_Intro' itself. Can be instantiated directly inside
    // 'static main()' without creating an '_01_Intro' object.
    static class Student {
        int rno;        // Instance variable
        String name;    // Instance variable
        double marks;   // Instance variable
    }


    // ------------------------------------------------------------------------
    // B. NON-STATIC INNER CLASS
    // ------------------------------------------------------------------------
    // Tied to an OBJECT (instance) of '_01_Intro'. Cannot be created directly
    // inside 'static main()' without an outer class instance (outerObj.new ...).
    class Student_inner {
        int rno;
        String name;
        double marks;
    }
}


// ----------------------------------------------------------------------------
// C. TOP-LEVEL (OUTSIDE) CLASS
// ----------------------------------------------------------------------------
// Defined outside '_01_Intro'. Top-level classes cannot be 'static' and are
// directly accessible anywhere within the same package.
class Student_outside {
    int rno;
    String name;
    double marks;
}
