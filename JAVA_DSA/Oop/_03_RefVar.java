package Java.JAVA_DSA;

/**
 * ============================================================================
 * OBJECT REFERENCE VARIABLES & CONSTRUCTOR CHAINING
 * ============================================================================
 * 1. Reference Variables (Stack vs. Heap): Non-primitive variables (like 'one'
 *    and 'two') live on the Stack and store memory addresses pointing to actual
 *    object instances allocated on the Heap.
 * 2. Reference Aliasing (two = one): Assigning one reference variable to
 *    another copies the memory address, NOT the object. Both references point
 *    to the exact same Heap object, so mutations via either reflect in both.
 * 3. Constructor Chaining (this(...)): Calling one constructor from another
 *    within the same class avoids code duplication during initialization.
 * 4. Time & Space Complexity:
 *    - Object Instantiation & Field Access: O(1) Time | O(1) Auxiliary Space
 *      per Student instance on the Heap.
 * ============================================================================
 */
public class _03_RefVar {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. PARAMETERIZED OBJECT INSTANTIATION
        // --------------------------------------------------------------------
        System.out.println("--- 1. Parameterized Object Instantiation ---");
        Student zero = new Student(16, "Kislay", 77.2f);
        System.out.println(zero.name);

        // --------------------------------------------------------------------
        // 2. REFERENCE ALIASING & DEFAULT CONSTRUCTOR CHAINING
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Reference Aliasing & Default Values ---");
        Student one = new Student();
        Student two = one;

        // calls default value
        System.out.println(one.name);
        System.out.println(two.name);

        // --------------------------------------------------------------------
        // 3. MUTATING SHARED OBJECT THROUGH REFERENCE 'one'
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Mutating Object via 'one' ---");
        // assign name to one
        one.name = "person1";
        System.out.println(one.name);
        System.out.println(two.name);

        // --------------------------------------------------------------------
        // 4. MUTATING SHARED OBJECT THROUGH REFERENCE 'two'
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Mutating Object via 'two' ---");
        // assign name to two
        two.name = "person2";
        System.out.println(one.name);
        System.out.println(two.name);

        // change in either one or two reflects in both one or two as both one and two referring to same object

        // --------------------------------------------------------------------
        // 5. COUNTERPART EXAMPLE: INDEPENDENT OBJECT COPY (DEEP/COPY CONSTRUCTOR)
        // --------------------------------------------------------------------
        System.out.println("\n--- 5. Counterpart: Independent Object Copy ---");
        Student three = new Student(one); // Creates a separate object on the Heap
        three.name = "person3";
        System.out.println("one.name (original): " + one.name);
        System.out.println("three.name (independent copy): " + three.name);
    }
}

// ============================================================================
// A. SUPPORTING CLASS: Student
//    Represents a student entity demonstrating instance variables, parameterized
//    constructors, constructor chaining via this(), and a copy constructor.
//    Time: O(1) per instantiation | Space: O(1) per instance
// ============================================================================
class Student {
    int rno;
    String name;
    float marks;

    // A.1 Parameterized Constructor
    Student(int rno, String name, float marks) {
        this.rno = rno;
        this.name = name;
        this.marks = marks;
    }

    // A.2 Default Constructor (Constructor Chaining)
    // default value
    Student() {
        this(0, "default", 0.0f);
    }

    // A.3 Counterpart Helper: Copy Constructor (creates an independent object)
    Student(Student other) {
        this.rno = other.rno;
        this.name = other.name;
        this.marks = other.marks;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Confusing Reference Copy with Object Copy: Writing 'Student two = one;'
 *    does NOT clone the object. If you need an independent copy that won't
 *    mutate the original, instantiate a new object using a copy constructor
 *    ('new Student(one)').
 * 2. NullPointerException on Uninitialized References: Declaring 'Student s;'
 *    inside a method without assigning 'new Student()' leaves it uninitialized
 *    (or 'null' if a field). Accessing 's.name' on a null reference throws a
 *    NullPointerException at runtime.
 * 3. Constructor Chaining Rule: 'this(...)' MUST be the very first statement
 *    inside a constructor; otherwise, the code will fail to compile.
 * 4. Same-Package Class Name Collisions: Because 'class Student' is package-private
 *    inside 'package Java.JAVA_DSA;', having another non-public 'class Student'
 *    in a different file within the exact same package will cause a "duplicate
 *    class" compilation error.
 * ============================================================================
 */