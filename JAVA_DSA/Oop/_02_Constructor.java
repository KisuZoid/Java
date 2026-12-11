/**
 * ============================================================================
 * CONSTRUCTORS (PLACEHOLDER): OBJECT INITIALIZATION
 * ============================================================================
 * 1. Constructor: special method-like block used to initialize objects.
 * 2. Name matches class name and has no return type.
 * 3. Runs at runtime when `new` creates an object on the Heap.
 * ============================================================================
 */
public class _02_Constructor {
    public static void main(String[] args) {
            Student kislay = new Student(); //this points to kislay here.
            System.out.println(kislay.marks);
            System.out.println(kislay.name);
            System.out.println(kislay.rno);
    }
}

class Student{
    int rno;
    String name;
    float marks;

    void greeting(){
        System.out.println("Hello! My name is" + name);
    }

    //we need a way to add the values of above properties object by object
    //we need one word to access every object -> this keyword 

    //constructor -> same name as class
    Student(){
        this.rno = 16;
        this.name = "Kislay Anand";
        this.marks = 77.2f;
    }
}

//constructor:
/*
    it is a special function, that runs wen you create an object and it allocates some variable. 
    
    Student Kislay = new Student(16, "Kislay Anand", 77.2);
    instead of adding the value separately, add those directly using constructor.
*/
