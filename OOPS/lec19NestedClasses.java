/*
 * ==========================================================================
 *  LEC 19 : NESTED CLASSES IN JAVA  (code + notes + questions)
 *  Run with:  javac Lec19NestedClasses.java && java Lec19NestedClasses
 *  (needs Java 16+ because of the static-method-in-inner-class demo)
 * ==========================================================================
 *
 *  PART A : NOTES
 *  --------------
 *  Nested class = a class declared inside another class.
 *
 *  Nested classes
 *   |-- Static nested class
 *   `-- Inner classes (non-static)
 *         |-- Member inner class  (class level)
 *         |-- Local class         (inside a method)
 *         `-- Anonymous class     (no name, created on the spot)
 *
 *  Why nest?  Group a helper with the only class that uses it, hide it
 *  (private), keep related code together.
 *
 *  +---------------+-------------+------------------+-------------------+
 *  | Type          | Outer obj   | Creation syntax  | Hidden Outer.this |
 *  |               | needed?     |                  |                   |
 *  +---------------+-------------+------------------+-------------------+
 *  | Static nested | No          | new Outer.In()   | No                |
 *  | Inner         | Yes         | outer.new In()   | Yes               |
 *  | Local         | Yes (inst.) | new Local()      | Yes               |
 *  | Anonymous     | Yes (inst.) | new Base(){...}  | Yes               |
 *  +---------------+-------------+------------------+-------------------+
 *
 *  Memory trick: static = independent, inner = attached to an Outer object.
 *
 *  1) STATIC NESTED
 *     - No hidden Outer reference.
 *     - Can use Outer's static members directly.
 *     - Outer's instance members only through an Outer reference (outer.y).
 *     - Uses: helper class, Builder pattern, Request/Response holder.
 *
 *  2) INNER
 *     - Every Inner object belongs to one Outer object (stores Outer.this).
 *     - Can use ALL Outer members directly (even private).
 *     - Create with outer.new Inner(); "new Outer.Inner()" is wrong.
 *     - Before Java 16 static members were not allowed in inner classes
 *       (inner = per-instance, static = per-class, they clashed).
 *       From Java 16 they ARE allowed.
 *
 *  3) LOCAL
 *     - Declared inside a method, visible only in that method.
 *     - Can use method variables only if they are EFFECTIVELY FINAL
 *       (never reassigned). Reason: the object can outlive the method, so
 *       Java copies the value in; the copy must never go out of sync.
 *
 *  4) ANONYMOUS
 *     - Nameless subclass (or interface implementation) created in one step.
 *       new Person(){...}  ==  class Guest extends Person + new Guest()
 *     - NO constructor (no name). Use an instance initializer block { }.
 *     - Can have fields and methods; captured locals must be effectively final.
 *     - Uses: one-off overrides, listeners, Comparator, Runnable.
 *
 *  Corrections to the lecture comments:
 *     - "Static int number"  ->  must be lowercase: static int number;
 *     - "outer.y //error"    ->  NOT an error. Only plain "y" is the error.
 *     - Hierarchy: Nested -> Static nested | Inner (member, local, anonymous)
 *
 *  PART B : RUNNABLE CODE  (below)
 *  PART C : QUESTIONS + ANSWERS  (at the very end of this file)
 * ==========================================================================
 */

public class Lec19NestedClasses {

    public static void main(String[] args) {

        System.out.println("=== 1. Static nested ===");
        StaticOuter.SNested s1 = new StaticOuter.SNested();      // no Outer object
        s1.fun();                                                // 4 then 7
        StaticOuter so = new StaticOuter();
        StaticOuter.SWithRef s2 = new StaticOuter.SWithRef(so);  // pass Outer yourself
        s2.fun();                                                // 4 then 7
        BankAccount acc = new BankAccount();
        System.out.println("Yearly interest: " + acc.computeInterest(1000)); // 90.0

        System.out.println("\n=== 2. Inner ===");
        InnerOuter io = new InnerOuter();
        InnerOuter.Inner in = io.new Inner();                    // correct syntax
        in.fun();                                                // 10
        // InnerOuter.Inner wrong = new InnerOuter.Inner();      // COMPILE ERROR
        InnerOuter.Inner.helper();                               // static in inner (Java 16+)

        System.out.println("\n=== 3. Local ===");
        new LocalOuter().greet();                                // Hello, Dhanno
        // Effectively final demo is inside LocalOuter.greetWithCounter()

        System.out.println("\n=== 4. Anonymous ===");
        Person p1 = new Person();
        p1.introduce();                                          // Person
        Person p2 = new Person() {                               // nameless subclass
            @Override
            void introduce() {
                System.out.println("Hi, I'm a Guest!");
            }
        };
        p2.introduce();                                          // Guest

        // Anonymous class from an interface + fields + initializer block
        Greeter g = new Greeter() {
            int times;                                           // field is allowed
            { times = 2; }                                       // initializer block (instead of constructor)
            // public Anonymous() {}                             // constructor NOT possible
            @Override
            public void greet(String name) {
                for (int i = 0; i < times; i++) {
                    System.out.println("Hello " + name);
                }
            }
        };
        g.greet("Dhanno");

        // Anonymous class using a local variable (must be effectively final)
        String prefix = "Msg: ";                                 // never reassigned -> OK
        Greeter g2 = new Greeter() {
            @Override
            public void greet(String name) {
                System.out.println(prefix + name);
            }
        };
        g2.greet("effectively final works");
        // prefix = "x";   // un-comment this and the line above fails to compile
    }
}

// --------------------------------------------------------------------------
// Anonymous class support
// --------------------------------------------------------------------------
class Person {
    void introduce() {
        System.out.println("Hi, I am a Person");
    }
}

interface Greeter {
    void greet(String name);
}

// --------------------------------------------------------------------------
// 1. Static nested classes
// --------------------------------------------------------------------------
class StaticOuter {
    static int x = 4;
    int y = 7;

    // Version A: no Outer reference at all
    static class SNested {
        static int number = 1;                   // static member is fine
        void fun() {
            System.out.println(x);               // OK: static member of Outer
            // System.out.println(y);            // ERROR: no hidden Outer.this
            System.out.println(new StaticOuter().y);  // OK: through an object
        }
    }

    // Version B: Outer reference passed through the constructor (as in lecture)
    static class SWithRef {
        StaticOuter outer;
        SWithRef(StaticOuter outer) {
            this.outer = outer;
        }
        void fun() {
            System.out.println(x);               // OK
            System.out.println(outer.y);         // OK (NOT an error)
        }
    }
}

// Real-world use: private helper class
class BankAccount {
    private static class InterestCalculator {
        static double calculateYearly(double principal, double rate) {
            return principal * rate;
        }
    }
    public double computeInterest(double principal) {
        return InterestCalculator.calculateYearly(principal, 0.09);
    }
}

// --------------------------------------------------------------------------
// 2. Inner class
// --------------------------------------------------------------------------
class InnerOuter {
    int y = 10;

    class Inner {
        void fun() {
            System.out.println(y);               // direct access via hidden Outer.this
        }
        static void helper() {                   // allowed only from Java 16
            System.out.println("static method inside inner class");
        }
    }
}

// --------------------------------------------------------------------------
// 3. Local class
// --------------------------------------------------------------------------
class LocalOuter {
    void greet() {
        String name = "Dhanno";                  // effectively final
        class Local {
            void sayHello() {
                System.out.println("Hello, " + name);
            }
        }
        Local local = new Local();
        local.sayHello();
    }

    void greetWithCounter() {
        int count = 0;
        count++;                                 // reassigned -> NOT effectively final
        class Local {
            void show() {
                // System.out.println(count);    // COMPILE ERROR if un-commented
            }
        }
        new Local().show();
    }
}

/*
 * ==========================================================================
 *  PART C : QUESTIONS AND ANSWERS
 * ==========================================================================
 *
 *  Q1. Why can't we write  new Outer.Inner()  for a non-static inner class?
 *  A1. An inner object is tied to an Outer object (it stores Outer.this).
 *      Without an Outer there is nothing to attach to. Use outer.new Inner().
 *
 *  Q2. Difference between a static nested class and an inner class?
 *  A2. Static nested: no hidden Outer reference, created with new Outer.In(),
 *      accesses Outer instance members only through a reference.
 *      Inner: hidden Outer.this, created with outer.new In(), accesses all
 *      Outer members directly.
 *
 *  Q3. Is  System.out.println(outer.y)  an error inside a static nested class?
 *  A3. No. Access through an Outer reference is allowed. Only plain "y" fails.
 *
 *  Q4. What is "effectively final" and why is it needed?
 *  A4. A local variable that is never reassigned after its first assignment.
 *      Local/anonymous objects can outlive the method, so Java copies the
 *      value into them; it must not change or the copy would be inconsistent.
 *
 *  Q5. Can an anonymous class have a constructor? What instead?
 *  A5. No (constructors need the class name). Use an instance initializer
 *      block { } for setup work.
 *
 *  Q6. Why were static members banned in inner classes before Java 16?
 *  A6. Inner classes are per-instance of Outer, while static means per-class;
 *      the language rules kept them apart. Java 16 relaxed this.
 *
 *  Q7. Which nested types hold a hidden reference to Outer?
 *  A7. Inner, local and anonymous (when created in an instance context).
 *      Static nested classes do not.
 *
 *  Q8. When to prefer a static nested class?
 *  A8. Whenever the nested class does not need the Outer instance (helpers,
 *      Builder, request/response holders). It avoids the hidden reference
 *      and possible memory leaks.
 *
 *  Q9. Is "new Person(){...}" the same as "class Guest extends Person"?
 *  A9. Yes, in effect: it creates a nameless subclass and its single
 *      instance at once.
 *
 *  Q10. Predict the output of the main method above?
 *  A10. Run it and compare. Each section prints under its own heading.
 * ==========================================================================
 */