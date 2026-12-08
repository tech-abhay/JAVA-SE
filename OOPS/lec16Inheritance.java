/*
 * ====================================================================
 *  LECTURE 16 (PART 2) : INHERITANCE
 *  Level : Basics -> Company level (Java SDE interview)
 * ====================================================================
 *  Run in VS Code:
 *    javac Lec16Inheritance.java
 *    java Lec16Inheritance
 *
 *  If your VS Code file is inside a folder named OOPS, add this as the
 *  very first line of code (above the imports):
 *       package OOPS;
 *
 *  Contents:
 *    PART A : What is inheritance (IS-A, extends, parent/child)
 *    PART B : Why inheritance (code reusability)
 *    PART C : What is inherited and what is not
 *    PART D : super keyword + constructor chaining
 *    PART E : Method overriding (rules) vs overloading
 *    PART F : Types of inheritance (single, multilevel, hierarchical,
 *             multiple, hybrid) + diamond problem
 *    PART G : protected and access in inheritance
 *    PART H : Object class (root of every class)
 *    PART I : Upcasting, downcasting, instanceof, polymorphism
 *    PART J : Field hiding and static method hiding
 *    PART K : Inheritance vs Composition (IS-A vs HAS-A)
 *    PART L : Real example (Employee payroll)
 *    PART M : Common mistakes
 *    PART N : Interview Q&A, coding tasks, revision (bottom of file)
 * ====================================================================
 */

import java.util.Objects;

public class Lec16Inheritance {

    // ================================================================
    // PART A : WHAT IS INHERITANCE
    // ================================================================
    /*
     *  Inheritance = a child class gets the variables and methods of a
     *  parent class, using the keyword  extends.
     *
     *      class Dog extends Animal { }
     *
     *  Names:
     *      Parent class = Super class = Base class
     *      Child class  = Sub class   = Derived class
     *
     *  IS-A relationship:
     *      A Dog IS-A Animal.   A Manager IS-A Employee.
     *      If the sentence sounds wrong, do not use inheritance.
     *      (A Car IS-A Engine? No. A Car HAS-A Engine -> composition.)
     *
     *  Real life: you inherit surname and some features from your parents,
     *  and you also add your own skills.
     *
     *  Rules:
     *    - Java allows only ONE parent class (no  extends A, B).
     *    - Every class has a parent. If you write none, it is Object.
     *    - A child can add new members and change (override) old ones.
     */

    // ================================================================
    // PART B : WHY INHERITANCE
    // ================================================================
    /*
     *  1. Code reusability  : write common code once in the parent
     *  2. Method overriding : child gives its own version of behaviour
     *  3. Runtime polymorphism : one parent reference, many child objects
     *  4. Easy maintenance  : fix in the parent, all children get the fix
     *  5. Logical structure : Animal -> Dog, Cat; Vehicle -> Car, Bike
     */

    // ================================================================
    // PART C : WHAT IS INHERITED AND WHAT IS NOT
    // ================================================================
    /*
     *  Child gets from parent:
     *     - public and protected members  (usable directly)
     *     - default members, ONLY if child is in the same package
     *  Child does NOT get access to:
     *     - private members (they exist inside the object, but the child
     *       cannot touch them directly. Use a public getter.)
     *     - constructors (never inherited, only called with super(...))
     *  Static members: accessible, but they are class-level (hidden,
     *  not overridden).
     *  Instance and static init blocks of the parent run, but are not
     *  "inherited" as members.
     */

    // ================================================================
    // PART D : super KEYWORD + CONSTRUCTOR CHAINING
    // ================================================================
    /*
     *  super has 3 uses:
     *     1. super.method()    -> call the parent's version of a method
     *     2. super.field       -> use the parent's field (if hidden)
     *     3. super(...)        -> call the parent's constructor
     *
     *  Constructor chaining rules:
     *     - Every constructor's FIRST line is this(...) or super(...).
     *     - If you write neither, Java adds  super();  for you.
     *     - If the parent has NO no-argument constructor, the child MUST
     *       call super(args) itself, otherwise: compile error.
     *     - this(...) and super(...) cannot both be in one constructor.
     *     - Parent constructor always finishes BEFORE the child's body.
     *     (Newer Java versions allow some code before super(), but the
     *      interview answer is: "super() must be the first statement".)
     */

    // ================================================================
    // PART E : METHOD OVERRIDING
    // ================================================================
    /*
     *  Overriding = child writes the same method (same name + same
     *  parameters) as the parent, with its own body.
     *
     *  Rules:
     *    1. Same name and same parameter list
     *    2. Return type: same, or a child type (covariant return)
     *    3. Access cannot be reduced:  public -> protected is ERROR,
     *       protected -> public is OK
     *    4. Cannot override  final, static, or private  methods
     *    5. Child cannot throw a NEW or BROADER checked exception
     *       (unchecked exceptions are fine)
     *    6. Always write @Override. The compiler then catches typos.
     *    7. Which version runs is decided at RUNTIME by the actual object.
     *
     *  Overloading vs Overriding:
     *   +----------------+---------------------------+---------------------------+
     *   |                | Overloading               | Overriding                |
     *   +----------------+---------------------------+---------------------------+
     *   | Where          | same class (or child)     | parent and child          |
     *   | Parameters     | MUST be different         | MUST be same              |
     *   | Decided        | compile time              | run time                  |
     *   | Also called    | compile-time polymorphism | runtime polymorphism      |
     *   | static/private | allowed                   | not allowed               |
     *   +----------------+---------------------------+---------------------------+
     */

    // ================================================================
    // PART F : TYPES OF INHERITANCE
    // ================================================================
    /*
     *   1. Single       :  A  <-  B                 (Animal <- Dog)
     *   2. Multilevel   :  A  <-  B  <-  C          (Animal <- Dog <- Puppy)
     *   3. Hierarchical :  A  <-  B,  A  <-  C      (Animal <- Dog, Animal <- Cat)
     *   4. Multiple     :  C extends A and B        NOT allowed with classes
     *   5. Hybrid       :  mix of the above         only possible using interfaces
     *
     *  Why no multiple inheritance with classes? DIAMOND PROBLEM:
     *
     *            Animal
     *            /    \
     *         Dog      Cat         If both Dog and Cat override sound(),
     *            \    /            which one would Hybrid inherit?
     *            Hybrid            Java avoids the confusion: one parent only.
     *
     *  Java gives multiple inheritance of TYPE through INTERFACES:
     *      class Duck implements Walker, Swimmer { }
     *  If both interfaces have the same default method, the class MUST
     *  override it (see Duck below). It can pick one with
     *  Walker.super.move().
     *
     *  Also: a class can extend one class AND implement many interfaces.
     *  An interface can extend many interfaces.
     */

    // ================================================================
    // PART I : UPCASTING / DOWNCASTING / POLYMORPHISM (NOTES)
    // ================================================================
    /*
     *  Upcasting   : Animal a = new Dog();     (child object, parent reference)
     *                Automatic and safe.
     *                You can call only methods that exist in Animal.
     *                But the Dog's overridden version runs (polymorphism).
     *  Downcasting : Dog d = (Dog) a;          (parent reference -> child type)
     *                Needs a cast. If the object is not really a Dog:
     *                ClassCastException at runtime.
     *                Check first:  if (a instanceof Dog d) { d.fetch(); }
     *
     *  Methods : decided by the OBJECT (runtime)   -> polymorphism
     *  Fields  : decided by the REFERENCE type     -> no polymorphism
     *  Static  : decided by the REFERENCE type     -> hiding
     */

    // ================================================================
    // PART K : INHERITANCE vs COMPOSITION
    // ================================================================
    /*
     *  Inheritance (IS-A)  : Dog IS-A Animal            -> extends
     *  Composition (HAS-A) : Car HAS-A Engine           -> a field
     *
     *  "Favour composition over inheritance" (famous design advice):
     *    - Inheritance is tight coupling: a change in the parent can
     *      break every child.
     *    - Composition is flexible: you can swap the part (Engine) at
     *      runtime, and you can reuse code without a fake IS-A.
     *  Use inheritance only for a true IS-A relation and when you want
     *  polymorphism. Otherwise use composition.
     *
     *  Famous wrong inheritance: Square extends Rectangle. A Square
     *  cannot freely change width and height separately, so code that
     *  works for Rectangle breaks for Square (Liskov Substitution
     *  Principle violation).
     */

    // ================================================================
    //                             MAIN
    // ================================================================
    public static void main(String[] args) {

        // ---------- PART B / D ----------
        System.out.println("===== PART B & D : basic inheritance + constructor chaining =====");
        Dog d = new Dog("Tommy");           // calls Animal constructor first
        d.eat();                            // inherited from Animal
        d.sound();                          // overridden in Dog
        d.fetch();                          // only Dog has this
        d.showSoundTypes();                 // super.sound() vs this sound()

        // ---------- PART F ----------
        System.out.println("\n===== PART F : multilevel (Animal <- Dog <- Puppy) =====");
        Puppy pup = new Puppy("Bruno");     // Animal, Dog, then Puppy constructor
        pup.eat();                          // from Animal
        pup.fetch();                        // from Dog
        pup.weep();                         // own method

        System.out.println("\n----- hierarchical (Animal <- Cat) -----");
        Cat cat = new Cat("Kitty");
        cat.sound();

        System.out.println("\n----- multiple inheritance through interfaces -----");
        Duck duck = new Duck();
        duck.move();

        // ---------- PART E ----------
        System.out.println("\n===== PART E : covariant return type =====");
        Animal a1 = new Animal("Generic").create();
        Dog dd = new Dog("Rex").create();       // returns Dog (no cast needed)
        System.out.println("   Animal.create() gave: " + a1.getClass().getSimpleName());
        System.out.println("   Dog.create() gave   : " + dd.getClass().getSimpleName());

        // Overload vs override: which method runs?
        Printer printer = new Printer();
        Object o = "hello";
        printer.show(o);                    // chosen by REFERENCE type at compile time
        printer.show("hello");              // String version

        // ---------- PART I ----------
        System.out.println("\n===== PART I : upcasting, downcasting, instanceof =====");
        Animal ref = new Dog("Sheru");      // upcasting
        ref.sound();                        // Dog's version runs (polymorphism)
        // ref.fetch();                     // ERROR: Animal type does not know fetch()
        if (ref instanceof Dog dog) {       // safe downcast (pattern matching)
            dog.fetch();
        }
        Animal ref2 = new Cat("Mini");
        try {
            Dog wrong = (Dog) ref2;         // Cat is not a Dog
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("   ClassCastException: a Cat cannot be cast to Dog");
        }

        // ---------- PART J ----------
        System.out.println("\n===== PART J : field hiding and static hiding =====");
        ParentBox pb = new ChildBox();
        System.out.println("   pb.label  (field)  = " + pb.label + "   <- reference type wins");
        pb.hello();                         // static: reference type wins
        pb.show();                          // method: object type wins

        // ---------- PART H ----------
        System.out.println("\n===== PART H : Object class methods =====");
        Coordinate c1 = new Coordinate(2, 5);
        Coordinate c2 = new Coordinate(2, 5);
        System.out.println("   c1 == c2      : " + (c1 == c2) + "   (different objects)");
        System.out.println("   c1.equals(c2) : " + c1.equals(c2) + "   (same values)");
        System.out.println("   same hashCode : " + (c1.hashCode() == c2.hashCode()));
        System.out.println("   toString      : " + c1);
        System.out.println("   Default toString of an Animal: " + new Animal("x").toStringDefault());

        // ---------- PART K ----------
        System.out.println("\n===== PART K : composition (HAS-A) =====");
        Car car = new Car(new Engine(150));
        car.start();

        // ---------- PART L ----------
        System.out.println("\n===== PART L : real example, payroll with polymorphism =====");
        Employee[] team = {
                new Employee("Asha", 40000),
                new Manager("Ravi", 60000, 15000),
                new Developer("Neha", 50000, 10)
        };
        double total = 0;
        for (Employee e : team) {                       // one loop, 3 different behaviours
            double pay = e.calculateSalary();           // runtime polymorphism
            System.out.println("   " + e.getName() + " (" + e.getClass().getSimpleName()
                    + ") salary = " + pay);
            total += pay;
        }
        System.out.println("   Total payroll = " + total);

        System.out.println("\nDone. Read the notes and Q&A at the bottom of the file.");
    }
}

// ====================================================================
//  Classes below are normal top-level classes in the same file.
// ====================================================================

// ---------------- PARENT ----------------
class Animal {
    protected String name;                       // protected: child can use it

    Animal(String name) {
        this.name = name;
        System.out.println("   Animal constructor  (name = " + name + ")");
    }

    void eat() {
        System.out.println("   " + name + " is eating");
    }

    void sound() {
        System.out.println("   " + name + " makes a sound");
    }

    Animal create() {                            // used for covariant return demo
        return new Animal("baby " + name);
    }

    String toStringDefault() {
        return super.toString().replaceAll("@.*", "@<hash>");   // Object's version
    }
}

// ---------------- SINGLE INHERITANCE ----------------
class Dog extends Animal {

    Dog(String name) {
        super(name);                             // must call parent constructor
        System.out.println("   Dog constructor");
    }

    @Override
    void sound() {                               // overriding
        System.out.println("   " + name + " barks");
    }

    void fetch() {                               // new method only in Dog
        System.out.println("   " + name + " fetches the ball");
    }

    void showSoundTypes() {
        super.sound();                           // parent's version
        this.sound();                            // child's version
    }

    @Override
    Dog create() {                               // covariant return: Dog is a child of Animal
        return new Dog("puppy of " + name);
    }
}

// ---------------- MULTILEVEL INHERITANCE ----------------
class Puppy extends Dog {

    Puppy(String name) {
        super(name);
        System.out.println("   Puppy constructor");
    }

    void weep() {
        System.out.println("   " + name + " is weeping");
    }
}

// ---------------- HIERARCHICAL INHERITANCE ----------------
class Cat extends Animal {

    Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println("   " + name + " meows");
    }
}

// ---------------- MULTIPLE INHERITANCE VIA INTERFACES ----------------
interface Walker {
    default void move() {
        System.out.println("   walking");
    }
}

interface Swimmer {
    default void move() {
        System.out.println("   swimming");
    }
}

class Duck implements Walker, Swimmer {
    @Override
    public void move() {                         // MUST override: both parents have move()
        Walker.super.move();                     // pick each parent's version
        Swimmer.super.move();
    }
}

// ---------------- OVERLOADING ----------------
class Printer {
    void show(Object o) {
        System.out.println("   show(Object) called");
    }

    void show(String s) {
        System.out.println("   show(String) called");
    }
}

// ---------------- FIELD / STATIC HIDING ----------------
class ParentBox {
    String label = "Parent field";

    static void hello() {
        System.out.println("   hello() from ParentBox (static)");
    }

    void show() {
        System.out.println("   show() from ParentBox");
    }
}

class ChildBox extends ParentBox {
    String label = "Child field";                // hides, does not override

    static void hello() {                        // hides, does not override
        System.out.println("   hello() from ChildBox (static)");
    }

    @Override
    void show() {                                // real override
        System.out.println("   show() from ChildBox");
    }
}

// ---------------- OBJECT CLASS METHODS ----------------
class Coordinate {
    private final int x;
    private final int y;

    Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {            // value based equality
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinate other = (Coordinate) o;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {                      // MUST be written with equals()
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Coordinate(" + x + ", " + y + ")";
    }
}

// ---------------- COMPOSITION ----------------
class Engine {
    private final int horsePower;

    Engine(int horsePower) {
        this.horsePower = horsePower;
    }

    void start() {
        System.out.println("   Engine of " + horsePower + " HP started");
    }
}

class Car {
    private final Engine engine;                 // Car HAS-A Engine

    Car(Engine engine) {
        this.engine = engine;
    }

    void start() {
        engine.start();
        System.out.println("   Car is moving");
    }
}

// ---------------- REAL EXAMPLE : PAYROLL ----------------
class Employee {
    private final String name;
    protected final double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    String getName() {
        return name;                             // private field -> public getter
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    private final double bonus;

    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return super.calculateSalary() + bonus;  // reuse the parent's logic
    }
}

class Developer extends Employee {
    private final int overtimeHours;

    Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    double calculateSalary() {
        return baseSalary + overtimeHours * 500;
    }
}

/*
 * ====================================================================
 *  PART M : COMMON MISTAKES
 * ====================================================================
 *   1. Using inheritance for HAS-A (Car extends Engine). Use composition.
 *   2. Parent has only Parent(String name), child has no constructor:
 *         class Child extends Parent { }      // ERROR
 *      Java adds super(); but Parent has no no-arg constructor.
 *   3. Forgetting @Override, then a typo creates a NEW method (no error!):
 *         void sond() { }    // never runs as sound()
 *   4. Reducing access while overriding (public -> protected = error).
 *   5. Thinking static methods or fields are overridden (they are hidden).
 *   6. Writing equals() without hashCode() (breaks HashMap / HashSet).
 *   7. Downcasting without instanceof (ClassCastException).
 *   8. Expecting the child's field value through a parent reference.
 *   9. Calling an overridable method inside a constructor (child fields
 *      are still default values: 0 / null).
 *  10. Deep inheritance trees (more than 3 levels). Hard to read and change.
 *  11. Trying: class C extends A, B   (multiple inheritance of classes).
 *  12. Using inheritance only to reuse a few lines of code.
 *
 * ====================================================================
 *  PART N : INTERVIEW QUESTIONS AND ANSWERS  (Java SDE)
 * ====================================================================
 *  Tip: give a 1-line answer, then a tiny example.
 *
 * --------------------------------------------------------------------
 *  LEVEL 1 : BASIC
 * --------------------------------------------------------------------
 *  Q1. What is inheritance?
 *  A1. A child class gets the properties and methods of a parent class
 *      using extends. It models an IS-A relationship and gives code reuse.
 *
 *  Q2. What are the types of inheritance in Java?
 *  A2. Single, multilevel, hierarchical with classes. Multiple and hybrid
 *      only through interfaces.
 *
 *  Q3. Why does Java not support multiple inheritance with classes?
 *  A3. Diamond problem: two parents with the same method make the
 *      child's choice ambiguous. Java allows one parent class, but many
 *      interfaces.
 *
 *  Q4. What is the super keyword?
 *  A4. Refers to the parent: super.method(), super.field, super(...)
 *      to call the parent constructor.
 *
 *  Q5. Are constructors inherited?
 *  A5. No. A child must call the parent constructor with super(...).
 *
 *  Q6. Which class is the parent of all classes?
 *  A6. java.lang.Object.
 *
 *  Q7. What is method overriding?
 *  A7. Child gives its own body to a parent method with the same
 *      signature. Decided at runtime.
 *
 *  Q8. Overloading vs overriding?
 *  A8. Overloading: same name, different parameters, same class,
 *      compile time. Overriding: same signature, parent and child,
 *      runtime. (See table in PART E.)
 *
 *  Q9. Can a child class access private members of the parent?
 *  A9. Not directly. It can use public/protected getters of the parent.
 *
 *  Q10. How do you stop a class from being inherited? A method from
 *       being overridden?
 *  A10. Mark the class final. Mark the method final.
 *
 * --------------------------------------------------------------------
 *  LEVEL 2 : INTERMEDIATE
 * --------------------------------------------------------------------
 *  Q11. What happens if the parent has no default constructor?
 *  A11. The child must call super(args) in every constructor, else
 *       compile error.
 *
 *  Q12. Can we use this() and super() together?
 *  A12. No. Both must be the first statement, so only one can be used
 *       in a constructor.
 *
 *  Q13. Can we override static, private and final methods?
 *  A13. No. Static is hidden, private is invisible to the child, final
 *       is blocked.
 *
 *  Q14. What is a covariant return type?
 *  A14. An overriding method can return a child type of the parent's
 *       return type (Animal create() -> Dog create()).
 *
 *  Q15. Can we reduce the access level while overriding?
 *  A15. No. Only keep it or widen it (protected -> public).
 *
 *  Q16. Rule for exceptions in overriding?
 *  A16. Child cannot throw a new or broader CHECKED exception. It may
 *       throw fewer, narrower or any unchecked exception.
 *
 *  Q17. What is upcasting and downcasting?
 *  A17. Upcast: child object in parent reference (safe, automatic).
 *       Downcast: parent reference to child type (needs a cast,
 *       can give ClassCastException; check with instanceof).
 *
 *  Q18. What is runtime polymorphism?
 *  A18. A parent reference calls an overridden method, and the version
 *       of the ACTUAL object runs. Example: Animal a = new Dog();
 *       a.sound() -> barks.
 *
 *  Q19. instanceof vs getClass()?
 *  A19. instanceof is true for the class and its children.
 *       getClass() == X.class is true only for exactly that class.
 *       equals() usually uses getClass() for strict type match.
 *
 *  Q20. Is a field overridden in the child?
 *  A20. No, it is hidden. Fields follow the reference type, methods
 *       follow the object type.
 *
 *  Q21. Methods of the Object class?
 *  A21. toString, equals, hashCode, getClass, clone, wait, notify,
 *       notifyAll (finalize is deprecated).
 *
 *  Q22. What is the equals() and hashCode() contract?
 *  A22. If a.equals(b) is true, their hashCode must be equal. If you
 *       override one, override the other, or HashMap/HashSet will fail
 *       to find your objects.
 *
 *  Q23. Can a class extend a class and implement an interface together?
 *  A23. Yes: class A extends B implements C, D { }  (extends first).
 *
 *  Q24. Can an interface extend a class?
 *  A24. No. An interface can extend only other interfaces (many).
 *
 *  Q25. What is the difference between IS-A and HAS-A?
 *  A25. IS-A = inheritance (extends). HAS-A = composition (a field
 *       of another class).
 *
 * --------------------------------------------------------------------
 *  LEVEL 3 : "WHAT IS THE OUTPUT?"
 * --------------------------------------------------------------------
 *  Q26.
 *      class P { P() { System.out.println("P"); } }
 *      class C extends P { C() { System.out.println("C"); } }
 *      new C();
 *  A26. P then C. Parent constructor runs first (super() added by Java).
 *
 *  Q27.
 *      class P { String t = "P"; }
 *      class C extends P { String t = "C"; }
 *      P ref = new C();
 *      System.out.println(ref.t);
 *  A27. P. Fields follow the reference type.
 *
 *  Q28.
 *      class P { void show() { print("P"); } }
 *      class C extends P { void show() { print("C"); } }
 *      P ref = new C();
 *      ref.show();
 *  A28. C. Overridden methods follow the actual object.
 *
 *  Q29.
 *      class P { static void hi() { print("P"); } }
 *      class C extends P { static void hi() { print("C"); } }
 *      P ref = new C();
 *      ref.hi();
 *  A29. P. Static methods are hidden, chosen by reference type.
 *
 *  Q30.
 *      class T { void show(Object o) { print("Object"); }
 *                void show(String s) { print("String"); } }
 *      Object o = "hi";
 *      new T().show(o);
 *  A30. Object. Overload choice is made at compile time using the
 *       reference type (Object), not the real object (String).
 *
 *  Q31.
 *      class P { P() { show(); } void show() { print("P"); } }
 *      class C extends P { int x = 5; void show() { print("x=" + x); } }
 *      new C();
 *  A31. x=0. Parent constructor runs before the child's field is set.
 *
 *  Q32.
 *      Animal a = new Animal();
 *      Dog d = (Dog) a;
 *  A32. Compiles, but ClassCastException at runtime (a is not a Dog).
 *
 *  Q33.
 *      Dog d = new Dog();
 *      Animal a = d;
 *      System.out.println(a == d);
 *  A33. true. Same object, two references.
 *
 *  Q34.
 *      class P { private void f() { print("P"); } void call() { f(); } }
 *      class C extends P { private void f() { print("C"); } }
 *      new C().call();
 *  A34. P. Private methods are not overridden, so call() uses P's own f().
 *
 *  Q35.
 *      System.out.println(new Object().equals(new Object()));
 *  A35. false. Default equals() compares references.
 *
 * --------------------------------------------------------------------
 *  LEVEL 4 : ADVANCED / DESIGN
 * --------------------------------------------------------------------
 *  Q36. Composition vs inheritance: which one and why?
 *  A36. Prefer composition. Inheritance couples the child to the
 *       parent's inside, so parent changes can break all children.
 *       Composition is flexible and can change at runtime. Use
 *       inheritance only for a real IS-A and when you need polymorphism.
 *
 *  Q37. Why is Square extends Rectangle a bad design?
 *  A37. Violates the Liskov Substitution Principle (LSP): code written
 *       for Rectangle (set width and height separately) behaves wrongly
 *       with a Square. A child must be usable wherever the parent is.
 *
 *  Q38. What is the fragile base class problem?
 *  A38. A small change in the parent class silently breaks child
 *       classes that depended on its behaviour. This is why classes not
 *       designed for inheritance should be final.
 *
 *  Q39. How does the JVM decide which overridden method to call?
 *  A39. Dynamic method dispatch: at runtime, JVM looks at the actual
 *       object's class (via its method table, "vtable") and calls that
 *       class's version.
 *
 *  Q40. What happens in a diamond with default methods?
 *  A40. If two interfaces give the same default method, the class must
 *       override it. It can choose with  InterfaceName.super.method().
 *       Class methods always win over interface defaults.
 *
 *  Q41. What is the difference between an abstract class and an
 *       interface? (preview of the next lecture)
 *  A41. Abstract class: single inheritance, can have state (fields),
 *       constructors, any access. Interface: many allowed, constants
 *       only, no state, describes a capability (what), not a base (is).
 *
 *  Q42. Why should we avoid calling overridable methods in constructors?
 *  A42. The child override may run before the child's fields are set
 *       (they are 0/null). Make the method final/private or the class final.
 *
 *  Q43. How do you design a class to be safely inheritable?
 *  A43. Document which methods are meant to be overridden, keep fields
 *       private, make other methods final, do not call overridable
 *       methods from constructors. Otherwise, mark the class final.
 *
 *  Q44. What is the order of initialization with inheritance?
 *  A44. Parent static, child static, parent instance block, parent
 *       constructor, child instance block, child constructor.
 *
 *  Q45. What are sealed classes (Java 17)?
 *  A45. sealed class Shape permits Circle, Square { } lets you control
 *       exactly which classes can extend it. Good for closed hierarchies.
 *
 * --------------------------------------------------------------------
 *  CODING TASKS COMPANIES GIVE (practice without looking)
 * --------------------------------------------------------------------
 *  T1. Shape -> Circle, Rectangle with area(). Loop over Shape[] and
 *      print every area (polymorphism).
 *  T2. Vehicle -> Car, Bike with speed(). Show constructor chaining
 *      with super(...).
 *  T3. Employee -> Manager, Developer with calculateSalary() (like
 *      above). Add an Intern.
 *  T4. Override equals() and hashCode() for a Student class. Show it
 *      works inside a HashSet.
 *  T5. Predict the output: parent/child with static block, instance
 *      block, constructors and an overridden method called from the
 *      parent constructor.
 *  T6. Build Car HAS-A Engine with composition, then swap the engine
 *      at runtime using a setter.
 *  T7. Two interfaces with the same default method, one class using
 *      both. Resolve the conflict.
 *
 * --------------------------------------------------------------------
 *  LAST-MINUTE REVISION
 * --------------------------------------------------------------------
 *   - extends = IS-A. One parent class only. Object is the root.
 *   - Constructors: not inherited; parent runs first; super() auto-added
 *   - super(...) or this(...) must be the FIRST line, never both
 *   - Override: same signature, same/child return, access not reduced,
 *     no new broader checked exceptions, use @Override
 *   - Cannot override: static (hidden), private, final, constructors
 *   - Methods -> object type (runtime). Fields/static -> reference type
 *   - Overload -> compile time. Override -> runtime
 *   - Upcast auto and safe. Downcast needs instanceof
 *   - Multiple inheritance only via interfaces. Same default method ->
 *     must override and use X.super.method()
 *   - equals() + hashCode() together
 *   - Prefer composition. Follow LSP
 *   - Init order: parent static, child static, parent object, child object
 * ====================================================================
 */