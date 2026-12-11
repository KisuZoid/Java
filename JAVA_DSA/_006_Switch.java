package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * SWITCH STATEMENTS (CLASSIC & ENHANCED), NESTED SWITCH & == VS .equals()
 * ============================================================================
 * 1. Classic switch: Matches a single variable against discrete case constants;
 *    requires 'break' to prevent fall-through into subsequent cases.
 * 2. Enhanced switch (->, Java 14+): Arrow syntax eliminates fall-through bugs,
 *    supports comma-separated case labels, and can return values as an expression.
 * 3. Nested switch: Placing one switch statement inside a case block of an outer
 *    switch to handle multi-level choices (e.g., Employee ID -> Department).
 * 4. == vs .equals(): '==' compares primitive values or object memory references,
 *    while '.equals()' compares the actual character content of Strings/objects.
 * ============================================================================
 */
public class _006_Switch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // --------------------------------------------------------------------
        // 1. IF-ELSE VS. CLASSIC SWITCH VS. ENHANCED SWITCH (STRINGS)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Fruit Switch Output ---");
        System.out.print("Enter fruit name: ");
        String fruit = in.nextLine();

        // mango or Mango => Small fruit, water melon or Water Melon => large fruit

        // Using if-else
        if (fruit.equals("apple") || fruit.equals("Apple")) {
            System.out.println("small fruit");
        }

        // Using classic switch
        switch (fruit) {
            case "mango", "Mango":
                System.out.println("small fruit");
                break;

            case "water melon":
                System.out.println("Large fruit");
                break;

            default:
                System.out.println("wrong fruit entered");
                break;
        }

        // New switch statement/syntax (arrow syntax -> no break needed):
        switch (fruit) {
            case "mango" -> System.out.println("small fruit");
            case "water melon" -> System.out.println("Large fruit");
            default -> System.out.println("wrong fruit entered");
        }

        // --------------------------------------------------------------------
        // 2. FALL-THROUGH GROUPING: WEEKDAY VS. WEEKEND
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Weekday vs. Weekend Output ---");
        System.out.print("Enter day number (1-7): ");
        int day = in.nextInt();

        // Classic switch using intentional fall-through across multiple cases
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;

            default:
                break;
        }

        // New switch statement/syntax with comma-separated labels:
        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
            default -> {
            }
        }

        // --------------------------------------------------------------------
        // 3. NESTED SWITCH STATEMENT (CLASSIC & ENHANCED)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Nested Switch Output ---");
        System.out.print("Enter employee ID (1, 2, or 3): ");
        int empId = in.nextInt();

        // Classic nested switch:
        switch (empId) {
            case 1:
                System.out.println("Kislay");
                break;
            case 2:
                System.out.println("Rahul");
                break;
            case 3:
                System.out.println("emp id: 3");

                // Consume leftover '\n' from nextInt() so nextLine() waits for actual input
                String dummy = in.nextLine(); // to consume the newline character after nextInt() i.e. nextInt will take the input but it will not consume the "enter" key i.e. the newline character. so we need to consume it before taking the next input, as nextLine() will take the input until it hits the newline character. if we don't consume it, then nextLine() will take the newline character as input and it will not wait for the user to enter the department id.

                System.out.print("Enter department (IT / Management): ");
                String departmentId = in.nextLine();
                switch (departmentId) {
                    case "IT":
                        System.out.println("IT");
                        break;
                    case "Management":
                        System.out.println("Management");
                        break;
                    default:
                        System.out.println("Wrong department id entered");
                        break;
                }
                break;
            default:
                System.out.println("Wrong employee id entered");
                break;
        }

        // New nested switch statement/syntax:
        switch (empId) {
            case 1 -> System.out.println("Kislay");
            case 2 -> System.out.println("Rahul");
            case 3 -> {
                System.out.println("emp id: 3");

                String dummy = in.nextLine();

                System.out.print("Enter department again (IT / Management): ");
                String departmentId = in.nextLine();
                switch (departmentId) {
                    case "IT" -> System.out.println("IT");
                    case "Management" -> System.out.println("Management");
                    default -> System.out.println("Wrong department id entered");
                }
            }
            default -> System.out.println("Wrong employee id entered");
        }

        // --------------------------------------------------------------------
        // 4. SWITCH EXPRESSION WITH 'yield' (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Switch can directly return a value; 'yield' returns a value from a block { }
        System.out.println("\n--- 4. Switch Expression with yield ---");
        String empRole = switch (empId) {
            case 1 -> "Lead Developer";
            case 2 -> "Analyst";
            case 3 -> {
                System.out.println("Evaluating multi-line block for empId 3...");
                yield "Department Specialist";
            }
            default -> "Guest";
        };
        System.out.println("Assigned Role: " + empRole);

        in.close();
    }
}

/*
 * ============================================================================
 * PERSONAL SWITCH, IF-ELSE & == VS .equals() NOTES (PRESERVED):
 * ============================================================================
 * break statement:
 *      Used to exit the switch block after a case is executed. If break is not
 *      used, the program will continue to execute the next cases until it
 *      encounters a break or reaches the end of the switch block.
 *
 * switch statement:
 *      Used to execute one block of code among many options based on the value
 *      of a variable.
 *
 * # Difference between switch and if-else:
 * 1. Syntax: Switch statements have a more concise syntax when dealing with
 *    multiple cases, while if-else statements can become verbose with many conditions.
 *
 * 2. Use Cases: Switch statements are typically used when you have a fixed set
 *    of possible values for a variable, while if-else statements are more flexible
 *    and can handle a wider range of conditions.
 *
 * 3. Performance: In some cases, switch statements can be more efficient than
 *    if-else statements, especially when dealing with a large number of cases,
 *    as they can be optimized by the compiler.
 *
 * # == and .equals() in Java:
 * 1. == operator:
 *    The == operator compares the references of two objects to check if they
 *    point to the same memory location. It is used for primitive data types and
 *    checks for value equality for them. For objects, it checks if both references
 *    point to the same object in memory.
 *    Ex: a -> "Kislay"
 *        b -> "Kislay"
 *        If a -> "Kislay" <- b (both point to same object) then a == b is true.
 *        If they point to different objects (a -> "Kislay", b -> "Kislay") then
 *        a == b is false because it checks the reference address.
 *
 * 2. .equals() method:
 *    The .equals() method is used to compare the contents of two objects for
 *    equality. It is defined in the Object class and can be overridden by classes
 *    to provide a specific implementation for comparing the contents of objects.
 *    For example, the String class overrides the .equals() method to compare the
 *    actual characters in the string rather than their memory addresses.
 *    Ex: a -> "Kislay"
 *        b -> "Kislay"
 *        Whether both point to the same object or different objects with "Kislay",
 *        a.equals(b) is true for both cases because it checks the value.
 * ============================================================================
 */
/*
package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * SWITCH STATEMENTS (CLASSIC & ENHANCED), NESTED SWITCH & == VS .equals()
 * ============================================================================
 * 1. Classic switch: Matches a single variable against discrete case constants;
 *    requires 'break' to prevent fall-through into subsequent cases.
 * 2. Enhanced switch (->, Java 14+): Arrow syntax eliminates fall-through bugs,
 *    supports comma-separated case labels, and can return values as an expression.
 * 3. Nested switch: Placing one switch statement inside a case block of an outer
 *    switch to handle multi-level choices (e.g., Employee ID -> Department).
 * 4. == vs .equals(): '==' compares primitive values or object memory references,
 *    while '.equals()' compares the actual character content of Strings/objects.
 * ============================================================================
 */
public class _006_Switch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // --------------------------------------------------------------------
        // 1. IF-ELSE VS. CLASSIC SWITCH VS. ENHANCED SWITCH (STRINGS)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Fruit Switch Output ---");
        System.out.print("Enter fruit name: ");
        String fruit = in.nextLine();

        // mango or Mango => Small fruit, water melon or Water Melon => large fruit

        // Using if-else
        if (fruit.equals("apple") || fruit.equals("Apple")) {
            System.out.println("small fruit");
        }

        // Using classic switch
        switch (fruit) {
            case "mango", "Mango":
                System.out.println("small fruit");
                break;

            case "water melon":
                System.out.println("Large fruit");
                break;

            default:
                System.out.println("wrong fruit entered");
                break;
        }

        // New switch statement/syntax (arrow syntax -> no break needed):
        switch (fruit) {
            case "mango" -> System.out.println("small fruit");
            case "water melon" -> System.out.println("Large fruit");
            default -> System.out.println("wrong fruit entered");
        }

        // --------------------------------------------------------------------
        // 2. FALL-THROUGH GROUPING: WEEKDAY VS. WEEKEND
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Weekday vs. Weekend Output ---");
        System.out.print("Enter day number (1-7): ");
        int day = in.nextInt();

        // Classic switch using intentional fall-through across multiple cases
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;

            default:
                break;
        }

        // New switch statement/syntax with comma-separated labels:
        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
            default -> {
            }
        }

        // --------------------------------------------------------------------
        // 3. NESTED SWITCH STATEMENT (CLASSIC & ENHANCED)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Nested Switch Output ---");
        System.out.print("Enter employee ID (1, 2, or 3): ");
        int empId = in.nextInt();

        // Classic nested switch:
        switch (empId) {
            case 1:
                System.out.println("Kislay");
                break;
            case 2:
                System.out.println("Rahul");
                break;
            case 3:
                System.out.println("emp id: 3");

                // Consume leftover '\n' from nextInt() so nextLine() waits for actual input
                String dummy = in.nextLine(); // to consume the newline character after nextInt() i.e. nextInt will take the input but it will not consume the "enter" key i.e. the newline character. so we need to consume it before taking the next input, as nextLine() will take the input until it hits the newline character. if we don't consume it, then nextLine() will take the newline character as input and it will not wait for the user to enter the department id.

                System.out.print("Enter department (IT / Management): ");
                String departmentId = in.nextLine();
                switch (departmentId) {
                    case "IT":
                        System.out.println("IT");
                        break;
                    case "Management":
                        System.out.println("Management");
                        break;
                    default:
                        System.out.println("Wrong department id entered");
                        break;
                }
                break;
            default:
                System.out.println("Wrong employee id entered");
                break;
        }

        // New nested switch statement/syntax:
        switch (empId) {
            case 1 -> System.out.println("Kislay");
            case 2 -> System.out.println("Rahul");
            case 3 -> {
                System.out.println("emp id: 3");

                String dummy = in.nextLine();

                System.out.print("Enter department again (IT / Management): ");
                String departmentId = in.nextLine();
                switch (departmentId) {
                    case "IT" -> System.out.println("IT");
                    case "Management" -> System.out.println("Management");
                    default -> System.out.println("Wrong department id entered");
                }
            }
            default -> System.out.println("Wrong employee id entered");
        }

        // --------------------------------------------------------------------
        // 4. SWITCH EXPRESSION WITH 'yield' (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Switch can directly return a value; 'yield' returns a value from a block { }
        System.out.println("\n--- 4. Switch Expression with yield ---");
        String empRole = switch (empId) {
            case 1 -> "Lead Developer";
            case 2 -> "Analyst";
            case 3 -> {
                System.out.println("Evaluating multi-line block for empId 3...");
                yield "Department Specialist";
            }
            default -> "Guest";
        };
        System.out.println("Assigned Role: " + empRole);

        in.close();
    }
}

/*
 * ============================================================================
 * PERSONAL SWITCH, IF-ELSE & == VS .equals() NOTES (PRESERVED):
 * ============================================================================
 * break statement:
 *      Used to exit the switch block after a case is executed. If break is not
 *      used, the program will continue to execute the next cases until it
 *      encounters a break or reaches the end of the switch block.
 *
 * switch statement:
 *      Used to execute one block of code among many options based on the value
 *      of a variable.
 *
 * # Difference between switch and if-else:
 * 1. Syntax: Switch statements have a more concise syntax when dealing with
 *    multiple cases, while if-else statements can become verbose with many conditions.
 *
 * 2. Use Cases: Switch statements are typically used when you have a fixed set
 *    of possible values for a variable, while if-else statements are more flexible
 *    and can handle a wider range of conditions.
 *
 * 3. Performance: In some cases, switch statements can be more efficient than
 *    if-else statements, especially when dealing with a large number of cases,
 *    as they can be optimized by the compiler.
 *
 * # == and .equals() in Java:
 * 1. == operator:
 *    The == operator compares the references of two objects to check if they
 *    point to the same memory location. It is used for primitive data types and
 *    checks for value equality for them. For objects, it checks if both references
 *    point to the same object in memory.
 *    Ex: a -> "Kislay"
 *        b -> "Kislay"
 *        If a -> "Kislay" <- b (both point to same object) then a == b is true.
 *        If they point to different objects (a -> "Kislay", b -> "Kislay") then
 *        a == b is false because it checks the reference address.
 *
 * 2. .equals() method:
 *    The .equals() method is used to compare the contents of two objects for
 *    equality. It is defined in the Object class and can be overridden by classes
 *    to provide a specific implementation for comparing the contents of objects.
 *    For example, the String class overrides the .equals() method to compare the
 *    actual characters in the string rather than their memory addresses.
 *    Ex: a -> "Kislay"
 *        b -> "Kislay"
 *        Whether both point to the same object or different objects with "Kislay",
 *        a.equals(b) is true for both cases because it checks the value.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. NullPointerException in switch(String):
*/