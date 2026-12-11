package Java.JAVA_DSA;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ============================================================================
 * ARRAYLIST IN JAVA: DYNAMIC ARRAYS, GENERICS & BUILT-IN METHODS
 * ============================================================================
 * 1. ArrayList (java.util.ArrayList): A resizable, dynamic array implementation
 *    of the List interface. Unlike standard arrays (int[]), its capacity grows
 *    automatically at runtime as new elements are added.
 * 2. Generics (<E>): Enforces compile-time type safety (e.g., ArrayList<Integer>).
 *    Collections cannot store raw primitives directly—you must use Wrapper
 *    classes (Integer, Double, Character, Boolean, String).
 * 3. Internal Resizing: Backed by a standard Object[] array internally (default
 *    initial capacity = 10). When full, it allocates a larger array (~1.5x
 *    current capacity) and copies existing elements over (amortized O(1) add).
 * 4. Key Methods & Time Complexity:
 *    - get(idx) / set(idx, val) : O(1) constant-time random access
 *    - add(val)                 : O(1) amortized (O(N) on resize)
 *    - add(idx, val) / remove() : O(N) due to shifting subsequent elements
 *    - contains(val)            : O(N) linear scan using .equals()
 * ============================================================================
 */
public class _017_ArrayList {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. INITIALIZING ARRAYLIST & ADDING ELEMENTS
        // --------------------------------------------------------------------
        System.out.println("--- 1. Initialization & add() Output ---");
        ArrayList<Integer> list = new ArrayList<>(5); // Initial capacity = 5 (auto-resizes beyond 5)
        Scanner in = new Scanner(System.in);

        // Adding elements to the ArrayList
        list.add(10);
        list.add(20);
        list.add(30);

        // Using loop to add elements to the ArrayList
        System.out.println("Enter 5 integers to add to the ArrayList:");
        for (int i = 0; i < 5; i++) {
            int element = in.nextInt();
            list.add(element);
        }

        System.out.println("add method: " + list);

        // --------------------------------------------------------------------
        // 2. ACCESSING, UPDATING & REMOVING ELEMENTS (get, set, remove)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. remove(), get() & set() Output ---");

        // Removing elements from the ArrayList
        list.remove(1); // Removing element at index 1 (value 20)
        System.out.println("remove method: " + list);

        // Getting elements from the ArrayList
        int element = list.get(0); // Getting element at index 0
        System.out.println("get method: " + element);

        // Setting elements in the ArrayList
        list.set(0, 100); // Setting element at index 0 to 100
        System.out.println("set method: " + list);

        // --------------------------------------------------------------------
        // 3. ITERATING OVER AN ARRAYLIST (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Traversing ArrayList (Index Loop vs. For-Each) ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " "); // Uses list.get(i), NOT list[i]
        }
        System.out.println();

        // --------------------------------------------------------------------
        // 4. QUERYING & CLEARING (size, contains, clear, isEmpty)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. size(), contains(), clear() & isEmpty() Output ---");

        // Size of the ArrayList
        int size = list.size();
        System.out.println("size method: " + size);

        // contains method
        boolean contains = list.contains(30);
        System.out.println("contains method: " + contains);

        // Clearing the ArrayList
        list.clear();
        System.out.println("clear method: " + list);

        // Checking if the ArrayList is empty
        boolean isEmpty = list.isEmpty();
        System.out.println("isEmpty method: " + isEmpty);

        in.close();
    }
}

/*
 * ============================================================================
 * PERSONAL ARRAYLIST & GENERICS NOTES (PRESERVED):
 * ============================================================================
 * // Syntax:
 *
 * ArrayList<E> variable_name = new ArrayList<>(default size);
 * E (generics) --> This generic is used to specify the type of elements that the
 * ArrayList will hold. It can be any object type, such as String, Double, etc.
 * We have to use wrapper classes for primitive datatypes.
 *
 * Default size is optional; if not provided, it will default to 10. --> Means it
 * holds 10 elements initially; it will automatically resize itself to hold more
 * elements. Even if we provide less than 10 (e.g., 5), it will hold that initial
 * capacity, and if we try to add more than that, it will automatically resize
 * itself to hold more elements.
 *
 * Used to store dynamic data, which means we can add or remove elements from
 * the list without worrying about the size of the list. It automatically resizes
 * itself when needed.
 *
 * Advanced features of ArrayList:
 * 1. Dynamic resizing: ArrayList automatically resizes itself when the number
 *    of elements exceeds its current capacity. This means that you can add as
 *    many elements as you want without worrying about the underlying array size.
 * 2. Random access: ArrayList allows for fast random access to elements using
 *    an index. This means that you can quickly retrieve any element from the
 *    list by its position.
 * 3. Built-in methods: ArrayList provides a wide range of built-in methods for
 *    adding, removing, and manipulating elements in the list. Some common methods
 *    include add(), remove(), get(), set(), size(), and clear().
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Bracket Syntax (list[i]) Does NOT Work on ArrayList:
 *    Unlike standard arrays, ArrayList is a class, not a language-level array.
 *    You cannot use 'list[0]' or 'list.length'—always use 'list.get(0)',
 *    'list.set(0, val)', and 'list.size()'.
 *
 * 2. Ambiguity in ArrayList<Integer>.remove():
 *    ArrayList has two overloaded remove methods:
 *      - list.remove(1)                  -> Removes the element AT INDEX 1!
 *      - list.remove(Integer.valueOf(1)) -> Removes the FIRST OCCURRENCE OF VALUE 1!
 *    Passing a raw 'int' always calls remove(int index), which can cause an
 *    IndexOutOfBoundsException if you meant to remove a value like 100.
 *
 * 3. Capacity vs. Size:
 *    Passing 'new ArrayList<>(5)' sets the initial backing capacity to 5, NOT
 *    its logical size—'list.size()' is still 0 until elements are added, so
 *    calling 'list.get(0)' or 'list.set(0, 10)' on an empty list throws
 *    IndexOutOfBoundsException.
 *
 * 4. ConcurrentModificationException During For-Each Removal:
 *    Never call 'list.remove(...)' directly inside an enhanced for-each loop
 *    ('for (int x : list)'), as it throws ConcurrentModificationException. Use
 *    an Iterator or iterate backward with an index loop instead.
 * ============================================================================
 */