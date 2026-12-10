/*
 * ============================================================
 *  LECTURE 18 (PART 1) : ABSTRACT CLASSES
 *  File name must be: lec18AbstractClasses.java
 *  Run: javac lec18AbstractClasses.java  ->  java lec18AbstractClasses
 * ============================================================
 *
 *  TOPICS (to the point):
 *   1. What is an abstract class
 *   2. 4 basic rules
 *   3. Your questions, each with working code:
 *        constructor? final? static? private? final method? no abstract method?
 *   4. Extra questions asked in SDE interviews
 *   5. Trap: calling abstract method inside constructor
 *   6. POJO (short note)
 *   7. Interview Q&A list
 */

import java.util.Arrays;

public class lec18AbstractClasses {

    // ========================================================
    // 1. WHAT IS AN ABSTRACT CLASS?
    // ========================================================
    // A half-complete class. Some work is done (normal methods),
    // some work is left for the child (abstract methods).
    //
    // Real life: a "recipe template". Steps like "heat oil" are fixed,
    // but "add the main ingredient" is decided by each dish.
    //
    // 2. FOUR BASIC RULES
    //   1) Cannot be instantiated directly:   new Animal()   -> ERROR
    //   2) Can have abstract methods (method WITHOUT body).
    //   3) Can ALSO have normal methods (with body).
    //   4) Made to be EXTENDED. The child must implement all abstract
    //      methods, or the child must be abstract too.
    // ========================================================

    static abstract class Animal {
        String name;

        // Q: Can an abstract class have a constructor?  YES.
        // We cannot call new Animal(), but the child's constructor calls it
        // using super(...) to set up the common fields.
        Animal(String name) {
            this.name = name;
            System.out.println("  Animal constructor: " + name);
        }

        abstract void makeSound();               // no body, child must write it

        void sleep() {                           // normal method, shared by all
            System.out.println("  " + name + " is Sleeping");
        }

        // Q: Can an abstract class have static methods?  YES.
        // static belongs to the class, so no object is needed.
        static void info() {
            System.out.println("  Animal.info(): static method inside abstract class");
        }

        // Q: Can an abstract class have private methods?  YES, but NOT abstract ones.
        // A private method cannot be overridden, so it cannot be abstract.
        private void secretHelper() {
            System.out.println("  (private helper doing internal work)");
        }

        void wakeUp() {
            secretHelper();                      // used inside the class only
            System.out.println("  " + name + " woke up");
        }

        // Q: Can an abstract class have final methods?  YES.
        // final = child cannot change it. Good for steps that must stay fixed.
        final void breathe() {
            System.out.println("  " + name + " is breathing (final, cannot be overridden)");
        }
    }

    static class Dog extends Animal {
        Dog() {
            super("Dog");                        // calls Animal(String)
        }

        @Override
        void makeSound() {
            System.out.println("  Dog is Making Sound: Woof");
        }
    }

    static class Cat extends Animal {
        Cat() {
            super("Cat");
        }

        @Override
        void makeSound() {
            System.out.println("  Cat is Making Sound: Meow");
        }
    }

    // ========================================================
    // Q: Can abstract class have NO abstract method?  YES.
    // Why do it? To STOP people from creating its object directly,
    // while still giving common code to children.
    // ========================================================
    static abstract class BaseLogger {
        void log(String msg) {
            System.out.println("  [LOG] " + msg);
        }
    }

    static class FileLogger extends BaseLogger {
    }

    // ========================================================
    // Q: Can abstract class implement an interface without
    //    implementing all its methods?  YES.
    // The remaining methods must be done by the first normal child.
    // ========================================================
    interface Flyable {
        void fly();
        void land();
    }

    static abstract class Bird implements Flyable {
        @Override
        public void land() {                     // done here
            System.out.println("  Bird is landing");
        }
        // fly() is not written here: Sparrow must do it
    }

    static class Sparrow extends Bird {
        @Override
        public void fly() {
            System.out.println("  Sparrow is flying");
        }
    }

    // ========================================================
    // 5. TRAP: calling an abstract method inside a constructor
    // ========================================================
    // Order of work: parent constructor runs BEFORE child's fields are set.
    // So the child's method sees default values (0, null, false).
    // ========================================================
    static abstract class Base {
        Base() {
            System.out.println("  Base constructor calls init()");
            init();                              // child's version runs!
        }

        abstract void init();
    }

    static class Impl extends Base {
        int x = 5;

        @Override
        void init() {
            System.out.println("  x inside init() = " + x);   // prints 0, not 5
        }
    }

    // ========================================================
    // 6. POJO (short note, full topic in autoboxing file)
    // ========================================================
    // POJO = Plain Old Java Object. A simple class: private fields +
    // getters/setters. No hard business logic, no framework needed.
    // Frameworks like Spring and Hibernate work with such classes.
    // ========================================================

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== Rule 1: cannot instantiate =====");
        // Animal x = new Animal("x");           // COMPILE ERROR: Animal is abstract
        System.out.println("  new Animal() is not allowed (see comment)");

        System.out.println("\n===== Parent reference, child object =====");
        Animal a = new Dog();                    // your original code
        a.makeSound();
        a.sleep();
        a.breathe();
        a.wakeUp();

        Animal c = new Cat();
        c.makeSound();

        System.out.println("\n===== Array of Animals (polymorphism) =====");
        Animal[] zoo = { new Dog(), new Cat() };
        for (Animal an : zoo) {
            an.makeSound();
        }

        System.out.println("\n===== static method in abstract class =====");
        Animal.info();                           // no object needed

        System.out.println("\n===== No abstract method inside =====");
        new FileLogger().log("Abstract class without abstract methods works");

        System.out.println("\n===== Abstract class implementing interface =====");
        Flyable f = new Sparrow();
        f.fly();
        f.land();

        System.out.println("\n===== Trap: abstract method in constructor =====");
        new Impl();

        System.out.println("\n===== Anonymous child of an abstract class =====");
        Animal anon = new Animal("Parrot") {     // implement on the spot, no named class
            @Override
            void makeSound() {
                System.out.println("  Parrot is Making Sound: Hello!");
            }
        };
        anon.makeSound();

        System.out.println("\n===== Quick demo: final and abstract together is illegal =====");
        System.out.println("  Try:  abstract final class X {}  -> compile error (see notes)");
        System.out.println("  Done. Classes seen: " + Arrays.asList("Animal", "Dog", "Cat", "Bird"));
    }
}

/*
 * ============================================================
 *  YOUR QUESTIONS: SHORT ANSWERS
 * ============================================================
 *  Can abstract class have a constructor?      YES (called through super()).
 *  Can we make an abstract class final?        NO  (abstract needs a child, final blocks children).
 *  Can it have static methods?                 YES.
 *  Can it have private methods?                YES, but only normal ones, never abstract.
 *  Can it have final methods?                  YES, child cannot override them.
 *  Can it have NO abstract method?             YES (used to block direct object creation).
 *
 *  ILLEGAL COMBINATIONS (abstract method + ...)
 *    abstract + final     -> final says "no override", abstract says "must override"
 *    abstract + private   -> private is invisible to child, so child can't write it
 *    abstract + static    -> static belongs to class, can't be overridden
 *    abstract constructor -> not possible (constructors are not inherited)
 *
 * ============================================================
 *  INTERVIEW Q&A (SDE ROLE)
 * ============================================================
 *  Q1. Why have a constructor in an abstract class if we can't create its object?
 *  A1. The child's constructor calls it with super(...) to set common fields.
 *
 *  Q2. Abstract class vs Interface?
 *  A2. Abstract class: one parent only, can hold state (fields), constructors,
 *      normal + abstract methods. Interface: many allowed, no state (only constants),
 *      contract + default/static methods. Use abstract class for related classes
 *      sharing code (IS-A). Use interface for a common ability.
 *
 *  Q3. Child class did not implement an abstract method. What happens?
 *  A3. Compile error, unless the child is also declared abstract.
 *
 *  Q4. Can an abstract class extend another class?  Implement interfaces?
 *  A4. Yes to both. (Extends one class, implements many interfaces.)
 *
 *  Q5. Can an abstract class have a main() method and run?
 *  A5. Yes. main is static, so no object is needed.
 *
 *  Q6. What if abstract class has no abstract method, is it useless?
 *  A6. No. It prevents direct instantiation but shares code (like BaseLogger).
 *
 *  Q7. Can we create an object of an abstract class using anonymous class?
 *  A7. We create an object of an anonymous CHILD, not of the abstract class itself.
 *
 *  Q8. What is the danger of calling an abstract/overridable method in a constructor?
 *  A8. Child's fields are not initialised yet, so it sees default values (x = 0 above).
 *
 *  Q9. Can abstract class have instance variables?
 *  A9. Yes (name in Animal). Interfaces cannot.
 *
 *  Q10. Which design pattern uses abstract classes?
 *  A10. Template Method (parent fixes the steps, children fill details).
 *
 *  Q11. Can an abstract class be instantiated if all methods are implemented?
 *  A11. No. The 'abstract' keyword alone blocks new, whatever the methods are.
 *
 *  Q12. Can we declare an abstract method inside a non-abstract class?
 *  A12. No. A class with even one abstract method must be declared abstract.
 *
 *  PRACTICE:
 *   1. Create abstract class Shape(name) with abstract area() and a normal
 *      describe(). Add Circle and Rectangle with constructors.
 *   2. Write abstract class Employee with abstract calculateSalary() and a
 *      final method printPayslip(). Try to override printPayslip in a child.
 *   3. Predict the output of the Base/Impl trap before running.
 *   4. Try 'abstract final void x();' and 'abstract private void y();'.
 *   5. Explain in 2 lines when you choose abstract class over interface.
 * ============================================================
 */