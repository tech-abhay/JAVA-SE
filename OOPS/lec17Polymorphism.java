/*
 * ============================================================
 *  LECTURE 17 (P1) : POLYMORPHISM + static / private / final / fields
 *  File name must be: lec17Polymorphism.java
 *  Run: javac lec17Polymorphism.java  ->  java lec17Polymorphism
 * ============================================================
 *
 *  TOPICS:
 *   1. What is polymorphism
 *   2. Static polymorphism  = Method Overloading (compile time)
 *   3. Dynamic polymorphism = Method Overriding  (runtime)
 *   4. static methods are NOT overridden (method hiding)   <- your code
 *   5. private methods cannot be overridden
 *   6. final: variable, method, class
 *   7. Fields (variables) are NOT polymorphic               <- VERY IMPORTANT
 */

public class lec17Polymorphism {

    // ========================================================
    // 1. WHAT IS POLYMORPHISM?
    // ========================================================
    // poly = many, morph = forms. Same call, different behaviour.
    //   1. Static  (compile time)  -> Overloading
    //   2. Dynamic (runtime)       -> Overriding
    // ========================================================

    // ========================================================
    // 2. STATIC POLYMORPHISM : METHOD OVERLOADING
    // ========================================================
    // Same name, different parameters (count / type / order), same class.
    // Compiler decides which one to call while compiling.
    static class Calculator {
        int add(int a, int b)           { return a + b; }
        int add(int a, int b, int c)    { return a + b + c; }
        double add(double a, double b)  { return a + b; }
    }

    // ========================================================
    // 3. DYNAMIC POLYMORPHISM : METHOD OVERRIDING
    // ========================================================
    // Child gives its own version of a parent's INSTANCE method.
    // Parent reference + child object -> the CHILD's method runs
    // (decided at runtime by the ACTUAL OBJECT).
    static class Animal {
        void sound() { System.out.println("Animal makes a sound"); }
    }

    static class Dog extends Animal {
        @Override
        void sound() { System.out.println("Dog barks"); }
    }

    // ========================================================
    // 4. STATIC METHODS ARE NOT OVERRIDDEN  (your A and B code)
    // ========================================================
    // static method belongs to the CLASS, not to the object.
    // Same static method in child = METHOD HIDING, not overriding.
    // So the call is decided at COMPILE time by the REFERENCE type.
    //
    //   A a = new B();
    //   a.fun();     // reference type is A -> A.fun() -> "Hello"
    static class A {
        static void fun() { System.out.println("Hello"); }

        void show()       { System.out.println("A.show (instance method)"); }

        String name = "A-field";               // used in section 7
    }

    static class B extends A {
        static void fun() { System.out.println("Bye!"); }          // hides A.fun()

        @Override
        void show()       { System.out.println("B.show (instance method)"); }

        String name = "B-field";               // hides A.name
    }

    // ========================================================
    // 5. PRIVATE METHODS CANNOT BE OVERRIDDEN
    // ========================================================
    // private = not visible to the child, so the child cannot override it.
    // If the child writes the same method, it is a brand new method.
    static class PrivateParent {
        private void secret() { System.out.println("PrivateParent.secret"); }

        void callSecret()     { secret(); }      // always calls PrivateParent's own secret()
    }

    static class PrivateChild extends PrivateParent {
        void secret()         { System.out.println("PrivateChild.secret"); }   // NOT an override
    }

    // ========================================================
    // 6. final KEYWORD  (3 places)
    // ========================================================
    //  final VARIABLE : value cannot change (constant).
    //  final METHOD   : child CANNOT override it.
    //  final CLASS    : nobody can inherit (extend) it.   e.g. String, Integer
    //
    //  final class Secret {}
    //  class Hacker extends Secret {}       // COMPILE ERROR
    static class Base {
        final void lockedMethod() { System.out.println("Base.lockedMethod: cannot be overridden"); }
    }

    static class Derived extends Base {
        // void lockedMethod() { }           // COMPILE ERROR: cannot override final method
    }

    // final method + polymorphism: since it can't be overridden, there is
    // only ONE version, so no runtime decision is needed.

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== 2. Overloading (compile time) =====");
        Calculator c = new Calculator();
        System.out.println(c.add(2, 3));          // add(int,int)
        System.out.println(c.add(2, 3, 4));       // add(int,int,int)
        System.out.println(c.add(2.5, 3.5));      // add(double,double)

        System.out.println("\n===== 3. Overriding (runtime) =====");
        Animal an = new Dog();                    // parent reference, child object
        an.sound();                               // Dog barks

        System.out.println("\n===== 4. static method: hiding, NOT overriding =====");
        A a = new B();
        a.fun();                                  // Hello  (decided by reference type A)
        B.fun();                                  // Bye!
        ((B) a).fun();                            // Bye!   (reference type is now B)
        a.show();                                 // B.show (instance method IS overridden)

        System.out.println("\n===== 5. private method =====");
        PrivateParent pp = new PrivateChild();
        pp.callSecret();                          // PrivateParent.secret (not the child's)

        System.out.println("\n===== 6. final =====");
        final int MAX = 10;                       // final variable
        // MAX = 20;                              // COMPILE ERROR
        System.out.println("MAX = " + MAX);

        final StringBuilder sb = new StringBuilder("Hi");
        sb.append(" there");                      // OK: object content can change
        // sb = new StringBuilder("x");           // COMPILE ERROR: reference can't change
        System.out.println(sb);

        new Derived().lockedMethod();

        System.out.println("\n===== 7. FIELDS ARE NOT POLYMORPHIC (very important) =====");
        A obj = new B();
        System.out.println(obj.name);             // A-field  (by REFERENCE type)
        System.out.println(((B) obj).name);       // B-field
        obj.show();                               // B.show   (methods follow the OBJECT)
    }
}

/*
 * ============================================================
 *  SUMMARY (revision table)
 * ============================================================
 *  Thing              Polymorphic?   Decided by          Why
 *  -----------------  -------------  ------------------  ---------------------------
 *  Instance method    YES            actual OBJECT       overriding, runtime
 *  static method      NO             REFERENCE type      belongs to class (hiding)
 *  private method     NO             class where written not visible to child
 *  final method       NO             -                   cannot be overridden
 *  Fields (variables) NO             REFERENCE type      variables are never overridden
 *  Overloaded method  compile-time   argument types      compile time polymorphism
 *
 *  final: variable = constant, method = no override, class = no inheritance.
 *
 *  CORRECTIONS TO COMMON NOTES:
 *   - "static belongs to object"  -> WRONG. static belongs to the CLASS.
 *   - "final in front of class object" -> final goes on a variable, method or class.
 *     A final variable holding an object: the reference can't change,
 *     but the object's contents can (see StringBuilder above).
 *
 *  PRACTICE:
 *   1. Predict the output: B b = new B(); b.fun();  and  A x = b; x.fun();
 *   2. Remove 'static' from both fun() methods. What does a.fun() print now? Why?
 *   3. Make PrivateParent.secret() protected. Does the output change? Why?
 *   4. Try to extend a final class and read the compiler error.
 *   5. Write 3 overloaded versions of print() and call each one.
 * ============================================================
 */