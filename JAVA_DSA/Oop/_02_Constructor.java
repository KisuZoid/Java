/**
 * ============================================================================
 * CONSTRUCTORS & THE 'this' KEYWORD: OBJECT INITIALIZATION
 * ============================================================================
 * 1. Constructor: A special function-like block that runs automatically when
 *                 you create an object using 'new'. It allocates and initializes
 *                 instance variables on the Heap instead of assigning them
 *                 one by one after creation.
 * 2. Rules: Name MUST match the class name exactly, and it has NO return type
 *           (not even void).
 * 3. 'this' keyword: Reference variable inside a class that points to the
 *                    current object invoking the constructor or method.
 * 4. Variable Shadowing: When a parameter has the exact same name as an instance
 *                        variable (e.g., rno = rno), 'this.rno = rno' is
 *                        mandatory to distinguish the instance variable from
 *                        the local parameter.
 * ============================================================================
 */
public class _02_Constructor {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. DEFAULT (NO-ARG) CONSTRUCTOR & 'this' REFERENCE
        // --------------------------------------------------------------------
        // Calls Student() -> inside that constructor, 'this' points to 'kislay'.
        Student kislay = new Student();
        System.out.println("--- 1. Default Constructor Output ---");
        System.out.println("Marks : " + kislay.marks);
        System.out.println("Name  : " + kislay.name);
        System.out.println("Rno   : " + kislay.rno);

        // --------------------------------------------------------------------
        // 2. INSTANCE METHODS USING 'this' (PRESERVED STUDY EXAMPLE)
        // --------------------------------------------------------------------
        // kislay.greeting();
        // kislay.changeName("Kittu");
        // kislay.greeting();
        /*
            Expected Output if uncommented:
            Hello! My name is Kislay Anand
            Hello! My name is Kittu
        */

        // --------------------------------------------------------------------
        // 3. PARAMETERIZED CONSTRUCTOR (CONSTRUCTOR OVERLOADING)
        // --------------------------------------------------------------------
        // Instead of adding values separately, pass them directly during creation.
        Student newKislay = new Student(16, "Kislay", 81.2f);
        System.out.println("\n--- 2. Parameterized Constructor Output ---");
        System.out.println("Marks : " + newKislay.marks);
        System.out.println("Name  : " + newKislay.name);
        System.out.println("Rno   : " + newKislay.rno);

        // --------------------------------------------------------------------
        // 4. COPY CONSTRUCTOR (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Creates a new object by copying properties from an existing object.
        Student copyKislay = new Student(newKislay);
        System.out.println("\n--- 3. Copy Constructor Output ---");
        System.out.println("Name  : " + copyKislay.name + " (Copied from newKislay)");

        // --------------------------------------------------------------------
        // 5. CONSTRUCTOR CHAINING WITH this(...) (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Calls the 2-argument constructor, which delegates to the 3-arg one.
        Student chainedStudent = new Student(25, "Anand");
        System.out.println("\n--- 4. Constructor Chaining Output ---");
        System.out.println("Name  : " + chainedStudent.name + ", Default Marks: " + chainedStudent.marks);
    }
}

// ----------------------------------------------------------------------------
// TOP-LEVEL CLASS WITH OVERLOADED CONSTRUCTORS & METHODS
// ----------------------------------------------------------------------------
class Student {
    int rno;
    String name;
    float marks;

    // ------------------------------------------------------------------------
    // A. INSTANCE METHODS
    // ------------------------------------------------------------------------
    void greeting() {
        System.out.println("Hello! My name is " + this.name);
    }

    void changeName(String newName) {
        this.name = newName;
    }

    // ------------------------------------------------------------------------
    // B. CONSTRUCTORS
    // ------------------------------------------------------------------------
    // We need a way to add the values of above properties object by object.
    // We need one word to access every object -> 'this' keyword.

    // 1. Default / No-Argument Constructor (same name as class)
    Student() {
        this.rno = 16;
        this.name = "Kislay Anand";
        this.marks = 77.2f;
    }

    // 2. Parameterized Constructor
    Student(int RollNo, String Name, float Marks) {
        this.rno = RollNo;
        this.name = Name;
        this.marks = Marks;

        /*
            PERSONAL NOTE ON 'this' & VARIABLE SHADOWING (PRESERVED):
            - When parameter names are DIFFERENT from instance variables:
              rno = RollNo; name = Name; marks = Marks; -> Works even without 'this'.
            - When parameter names are the SAME as instance variables (shadowing):
              rno = rno; name = name; marks = marks; -> Won't work (assigns parameter to itself).
              Here, 'this' is mandatory (this.rno = rno) to refer to the current instance.
        */
    }

    // 3. Copy Constructor (Takes another Student object as parameter)
    Student(Student other) {
        this.rno = other.rno;
        this.name = other.name;
        this.marks = other.marks;
    }

    // 4. Constructor Chaining: Calling one constructor from another using this(...)
    // Rule: this(...) MUST be the very first statement inside the constructor.
    Student(int RollNo, String Name) {
        this(RollNo, Name, 0.0f); // Calls Student(int, String, float) above
    }
}

/*
 * ============================================================================
 * PERSONAL SUMMARY NOTES (PRESERVED):
 * ============================================================================
 * Constructor:
 * It is a special function that runs when you create an object, and it
 * allocates/initializes variables.
 *
 * Example:
 * Student Kislay = new Student(16, "Kislay Anand", 77.2f);
 * Instead of adding values separately, add those directly using a constructor.
 * ============================================================================
 */
