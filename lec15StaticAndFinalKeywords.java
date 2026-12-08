/*
 * ============================================================
 *  LECTURE 15 : static AND final IN JAVA  (Basic -> Advanced)
 * ============================================================
 *  How to run in VS Code:
 *    1. Save this file as StaticAndFinal.java (name must match the class).
 *    2. Click "Run" above main(), or in terminal:
 *         javac StaticAndFinal.java
 *         java StaticAndFinal
 *    3. To test String[] args:  java StaticAndFinal hello 5
 *
 *  What you will learn:
 *    PART 1  : Types of variables
 *    PART 2  : static variable
 *    PART 3  : static method
 *    PART 4  : Rules of static
 *    PART 5  : static block and instance block (order of execution)
 *    PART 6  : final keyword (variable, method, class)
 *    PART 7  : static final (constants)
 *    PART 8  : Why main() is static + String[] args
 *    PART 9  : Advanced (static nested class, Singleton, method hiding)
 *    PART 10 : Common mistakes and interview questions
 * ============================================================
 */

public class lec15StaticAndFinalKeywords {

    // ========================================================
    // PART 1 : TYPES OF VARIABLES
    // ========================================================
    /*
     * 1) Instance variable
     *    - Declared inside class, outside methods, WITHOUT static.
     *    - Every object gets its OWN copy.
     *    - Example: name, age
     *
     * 2) Class variable (static variable)
     *    - Declared with the static keyword.
     *    - Only ONE copy, shared by ALL objects.
     *    - Example: college
     *
     * 3) Local variable
     *    - Declared inside a method / block.
     *    - Lives only while that method runs.
     *    - Must be given a value before use.
     */

    // ========================================================
    // PART 2 + 3 : STATIC VARIABLE AND STATIC METHOD
    // ========================================================
    /*
     * static = "belongs to the CLASS, not to the object".
     *
     * Real life example:
     *   Every student has their own name and age (instance).
     *   But all students study in the same college (static).
     *   If the college name changes, it changes for everyone.
     *
     * We use "static class" here only so we can keep many small classes
     * inside one file. (Part 9 explains why.)
     */
    static class Student {
        // instance variables : separate for each student
        String name;
        int age;
        int rollNumber;

        // static variables : shared by all students
        static String college = "RGPV BHOPAL";
        static int totalStudents = 0;   // counts how many objects were created

        // Constructor
        // Note: we do NOT pass 'college' here, because it is shared.
        Student(String name, int age, int rollNumber) {
            this.name = name;
            this.age = age;
            this.rollNumber = rollNumber;
            totalStudents++;            // every new student increases the count
        }

        // instance method : needs an object to call
        void showDetails() {
            System.out.println(name + " | " + age + " | " + rollNumber + " | " + college);
        }

        // static method : can be called WITHOUT an object
        static void showCollege() {
            System.out.println("College = " + college);
            // System.out.println(name);  // ERROR: static method can't use instance variable
        }
    }

    // ========================================================
    // PART 5 : STATIC BLOCK, INSTANCE BLOCK, CONSTRUCTOR
    // ========================================================
    /*
     * Order of execution when an object is created:
     *   1. static block      -> runs ONLY ONCE, when class is loaded first time
     *   2. instance block    -> runs EVERY time an object is created (before constructor)
     *   3. constructor       -> runs EVERY time an object is created
     *
     * Use of static block: complex setup of static variables.
     * If there are many static blocks, they run top to bottom.
     */
    static class Demo {
        static int a;
        int b;

        static {
            System.out.println("1. Static block (only once)");
            a = 10;
        }

        {
            System.out.println("2. Instance block (every object)");
            b = 20;
        }

        Demo() {
            System.out.println("3. Constructor (every object)");
        }
    }

    // ========================================================
    // PART 6 : final KEYWORD
    // ========================================================
    /*
     * final = "cannot be changed".
     *
     *  final variable -> value can be set only ONE time (becomes constant)
     *  final method   -> cannot be overridden by a child class
     *  final class    -> cannot be extended (inherited). Example: String class
     *
     * Blank final variable:
     *   A final variable with no value at declaration.
     *   It MUST be assigned once in the constructor.
     *   Useful when each object needs a different, but unchangeable, value.
     */
    static class Account {
        final int accountNumber;        // blank final : set in constructor only
        double balance;

        Account(int accountNumber, double balance) {
            this.accountNumber = accountNumber;   // allowed (first and only assignment)
            this.balance = balance;
        }
        // accountNumber = 5;   // ERROR: cannot change a final variable later
    }

    static class Animal {
        final void breathe() {                    // final method
            System.out.println("Animal is breathing");
        }

        void sound() {                            // normal method
            System.out.println("Animal makes a sound");
        }
    }

    static class Dog extends Animal {
        // void breathe() { }   // ERROR: cannot override a final method

        @Override
        void sound() {                            // allowed
            System.out.println("Dog barks");
        }
    }

    static final class Utility {                  // final class
        static int square(int n) {
            return n * n;
        }
    }
    // class MyUtility extends Utility { }   // ERROR: cannot extend a final class

    // ========================================================
    // PART 7 : static final (CONSTANTS)
    // ========================================================
    /*
     * static final = one shared value that never changes.
     * Naming rule: UPPER_CASE with underscores.
     * Example in Java itself: Math.PI, Integer.MAX_VALUE
     */
    static class Circle {
        static final double PI = 3.14159;         // constant
        static final int MAX_RADIUS = 100;

        static double area(double radius) {
            return PI * radius * radius;
        }
    }

    // ========================================================
    // PART 9 : ADVANCED
    // ========================================================

    /*
     * 9.1  STATIC NESTED CLASS
     *   A class written inside another class.
     *   - Without static (inner class): needs an object of the outer class.
     *   - With static  (nested class) : can be created directly.
     *   Our main() is static, so it can create only static nested classes
     *   directly. That is why we wrote "static class Student".
     *   (Forgetting static causes: "non-static variable this cannot be
     *   referenced from a static context".)
     */

    /*
     * 9.2  SINGLETON PATTERN (very common use of static)
     *   Goal: only ONE object of the class in the whole program.
     *   Steps:
     *     - make constructor private (nobody can use 'new')
     *     - keep one static final object
     *     - give a static method to get it
     */
    static class Singleton {
        private static final Singleton INSTANCE = new Singleton();

        private Singleton() {
            System.out.println("Singleton object created");
        }

        static Singleton getInstance() {
            return INSTANCE;
        }
    }

    /*
     * 9.3  STATIC METHOD HIDING (not overriding)
     *   Static methods are tied to the CLASS, so there is no runtime
     *   polymorphism. If child writes a static method with the same
     *   name, it HIDES the parent one. Which one runs depends on the
     *   reference TYPE, not on the actual object.
     */
    static class Parent {
        static void greet() {
            System.out.println("Hello from Parent");
        }
    }

    static class Child extends Parent {
        static void greet() {
            System.out.println("Hello from Child");
        }
    }

    // ========================================================
    // PART 8 : WHY main() IS static  +  String[] args
    // ========================================================
    /*
     * public static void main(String[] args)
     *
     *  public  -> JVM must be able to call it from outside the class
     *  static  -> JVM calls it BEFORE any object exists.
     *             If it was not static, JVM would need to create an object
     *             first, and it would not know which constructor to use.
     *  void    -> it returns nothing to the JVM
     *  main    -> the fixed name the JVM looks for
     *  String[] args -> command line arguments, stored as text (String).
     *             Run:  java StaticAndFinal hello 5
     *             Then: args[0] = "hello", args[1] = "5"
     *             If nothing is passed, args is an EMPTY array (not null).
     */
    public static void main(String[] args) {

        // ----- PART 2 + 3 demo -----
        System.out.println("===== PART 2 & 3 : static variable and method =====");
        Student.showCollege();                       // call static method using class name

        Student s1 = new Student("Abhay", 22, 127);  // 22, NOT 022 (see Part 10)
        Student s2 = new Student("Rahul", 21, 128);
        s1.showDetails();
        s2.showDetails();

        Student.college = "RGPV";                    // change once, changes for all
        s1.showDetails();
        s2.showDetails();
        System.out.println("Total students = " + Student.totalStudents);   // 2

        // ----- PART 5 demo -----
        System.out.println("\n===== PART 5 : execution order =====");
        System.out.println("Creating first object:");
        new Demo();
        System.out.println("Creating second object (no static block this time):");
        new Demo();

        // ----- PART 6 demo -----
        System.out.println("\n===== PART 6 : final =====");
        Account acc = new Account(1001, 5000);
        System.out.println("Account no = " + acc.accountNumber);

        new Dog().breathe();
        new Dog().sound();
        System.out.println("Square of 5 = " + Utility.square(5));

        // final with objects (reference):
        // the REFERENCE cannot change, but the OBJECT's content can.
        final StringBuilder sb = new StringBuilder("Hi");
        sb.append(" there");                         // allowed: changing the content
        // sb = new StringBuilder("New");            // ERROR: changing the reference
        System.out.println(sb);

        // ----- PART 7 demo -----
        System.out.println("\n===== PART 7 : static final =====");
        System.out.println("PI = " + Circle.PI);
        System.out.println("Area (r=2) = " + Circle.area(2));

        // ----- PART 9 demo -----
        System.out.println("\n===== PART 9 : advanced =====");
        Singleton one = Singleton.getInstance();
        Singleton two = Singleton.getInstance();
        System.out.println("Same object? " + (one == two));           // true

        Parent p = new Child();
        p.greet();                                   // Parent's greet (hiding, not overriding)

        // ----- PART 8 demo -----
        System.out.println("\n===== PART 8 : String[] args =====");
        System.out.println("Number of arguments = " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }
    }
}

/*
 * ============================================================
 *  PART 4 : RULES OF static  (quick revision)
 * ============================================================
 *  1. static method can use ONLY static members directly.
 *     To use instance members, create an object first.
 *  2. 'this' and 'super' cannot be used inside static methods.
 *  3. static variables are created once, when the class loads.
 *  4. static methods cannot be overridden (only hidden).
 *  5. Access static members with ClassName.member (clear and clean),
 *     not with object.member.
 *  6. Instance members CAN use static members directly.
 *  7. Local variables cannot be static.
 *
 * ============================================================
 *  PART 10 : COMMON MISTAKES
 * ============================================================
 *  1. Missing semicolon after "new Student(...)".
 *  2. Octal trap: 022 is BASE 8 = 18. Never start a number with 0.
 *  3. Inner class without static, created inside static main().
 *  4. Setting a static variable from a constructor: every new object
 *     will overwrite the shared value.
 *  5. File name must match the public class name (StaticAndFinal.java).
 *  6. Using class names in lowercase. Use PascalCase.
 *
 * ============================================================
 *  INTERVIEW QUESTIONS
 * ============================================================
 *  Q1. Difference between static and instance variable?
 *      static = one shared copy; instance = one copy per object.
 *  Q2. Can we override a static method?
 *      No. It is hidden, not overridden.
 *  Q3. Can we overload a static method?
 *      Yes.
 *  Q4. When does a static block run?
 *      Once, when the class is first loaded, before main body.
 *  Q5. Can a final variable be changed?
 *      No. For a final object reference, the object's data can change,
 *      but the reference cannot point to a new object.
 *  Q6. Can a class be both abstract and final?
 *      No. Abstract needs inheritance; final blocks it.
 *  Q7. Is main() allowed to be non-static?
 *      It compiles, but the JVM will not run it as the entry point.
 *  Q8. What is the difference between final, finally and finalize?
 *      final = keyword (constant/no override/no inherit);
 *      finally = block that always runs after try-catch;
 *      finalize = old method called by garbage collector (deprecated).
 * ============================================================
 */