/*
 * ====================================================================
 *  LECTURE 16 (PART 1) : ENCAPSULATION + ACCESS MODIFIERS + PACKAGES
 *  Level : Basics -> Company level (Java SDE interview)
 * ====================================================================
 *  Run in VS Code:
 *    javac Lec16Encapsulation.java
 *    java Lec16Encapsulation
 *
 *  If your VS Code file is inside a folder named OOPS, add this as the
 *  very first line of code (above the imports):
 *       package OOPS;
 *  (Here it is left out so the file runs from anywhere.)
 *
 *  Contents:
 *    PART A : What is Encapsulation
 *    PART B : The problem WITHOUT encapsulation
 *    PART C : Access modifiers (public, protected, default, private)
 *    PART D : Getters and setters (with validation)
 *    PART E : Benefits of encapsulation
 *    PART F : Encapsulation vs Abstraction (interview favourite)
 *    PART G : Common trap: getter that leaks a List
 *    PART H : Read-only, write-only, immutable, record
 *    PART I : PACKAGES (user-defined, built-in, production structure)
 *    PART J : Common mistakes
 *    PART K : Interview Q&A, coding tasks, revision (bottom of file)
 * ====================================================================
 */

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static java.lang.Math.max;       // static import (uses what you learned in lec 15)

public class Lec16Encapsulation {

    // ================================================================
    // PART A : WHAT IS ENCAPSULATION
    // ================================================================
    /*
     *  Encapsulation = wrapping DATA (variables) and CODE (methods) together
     *  in one class, and HIDING the data from outside.
     *  Outside code can touch the data only through public methods.
     *
     *  Real life example: a medicine CAPSULE.
     *    - the powder (data) is hidden inside
     *    - you can only swallow the capsule (use public methods)
     *
     *  Another example: an ATM.
     *    - You cannot reach into the bank and change your balance.
     *    - You press buttons (deposit / withdraw). The ATM checks rules.
     *
     *  How to do it in Java (3 steps):
     *    1. Make variables  private
     *    2. Give public getters (to read) and setters (to change)
     *    3. Put rules (validation) inside those methods
     *
     *  Encapsulation is also called DATA HIDING.
     */

    // ================================================================
    // PART C : ACCESS MODIFIERS
    // ================================================================
    /*
     *  Access modifier = who is allowed to use a variable / method / class.
     *
     *  +-----------+------------+--------------+------------------+-----------+
     *  | Modifier  | Same class | Same package | Subclass in      | Any other |
     *  |           |            |              | ANOTHER package  | package   |
     *  +-----------+------------+--------------+------------------+-----------+
     *  | private   |    YES     |      NO      |        NO        |    NO     |
     *  | (default) |    YES     |     YES      |        NO        |    NO     |
     *  | protected |    YES     |     YES      |   YES (by        |    NO     |
     *  |           |            |              |   inheritance)   |           |
     *  | public    |    YES     |     YES      |       YES        |   YES     |
     *  +-----------+------------+--------------+------------------+-----------+
     *
     *  - "default" means you wrote NO modifier. Also called package-private.
     *    (The word "default" is NOT written in code.)
     *  - Order from most hidden to most open:
     *        private  <  default  <  protected  <  public
     *  - A top-level class can be only public or default. Never private or
     *    protected. (Nested classes can be any of the four.)
     *  - Rule of thumb: start with private, open up only if really needed.
     */

    // ================================================================
    // PART E : BENEFITS OF ENCAPSULATION
    // ================================================================
    /*
     *  1. Data safety       : nobody can set balance = -99999 directly
     *  2. Validation        : rules live in one place (the setter)
     *  3. Flexibility       : you can change the inside (e.g. int -> long)
     *                         without breaking code that uses the class
     *  4. Easy maintenance  : bugs about one field are found in one class
     *  5. Read-only / write-only control : give only a getter, or only a setter
     *  6. Easy testing and debugging : put one breakpoint in the setter
     *  7. Loose coupling    : other classes depend on methods, not variables
     */

    // ================================================================
    // PART F : ENCAPSULATION vs ABSTRACTION
    // ================================================================
    /*
     *  Encapsulation : HOW we protect data.   (private fields + methods)
     *                  Focus: data hiding. Done with access modifiers.
     *  Abstraction   : WHAT we show to the user, hide the complex work.
     *                  Focus: hiding implementation details.
     *                  Done with abstract classes and interfaces.
     *
     *  One line each:
     *   Encapsulation = "wrap and protect"
     *   Abstraction   = "show only what is needed"
     *
     *  Example: Car. The steering wheel and pedals are the abstraction.
     *  The engine sealed under the bonnet is the encapsulation.
     */

    // ================================================================
    // MAIN : RUNNABLE DEMOS
    // ================================================================
    public static void main(String[] args) {

        // ---------- PART B ----------
        System.out.println("===== PART B : problem WITHOUT encapsulation =====");
        BadAccount bad = new BadAccount();
        bad.balance = -99999;      // nobody stops us!
        System.out.println("   Bad account balance = " + bad.balance + "   <- nonsense value");

        // ---------- PART D ----------
        System.out.println("\n===== PART D : BankAccount (with encapsulation) =====");
        BankAccount ba = new BankAccount("SB1001", 1000);
        ba.deposit(500);
        ba.withdraw(179);
        System.out.println("   Balance = " + ba.getBalance());      // 1321.0
        // ba.balance = 5;       // ERROR: balance has private access in BankAccount

        try {
            ba.withdraw(100000);
        } catch (IllegalStateException e) {
            System.out.println("   Blocked: " + e.getMessage());
        }
        try {
            ba.deposit(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("   Blocked: " + e.getMessage());
        }

        BankAccount other = new BankAccount("SB1002", 50);
        System.out.println("   ba richer than other? " + ba.isRicherThan(other));

        System.out.println("\n----- Student with getters/setters -----");
        Student s1 = new Student("Abhay", 127, 22, "RGPV BHOPAL");
        s1.setAge(23);
        System.out.println("   " + s1);
        try {
            s1.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("   Blocked: " + e.getMessage());
        }
        // s1.setRollNumber(5);   // ERROR: no such method. Roll number is READ-ONLY.

        // ---------- PART G ----------
        System.out.println("\n===== PART G : getter that leaks internal data =====");
        LeakyCourse leaky = new LeakyCourse();
        leaky.addSubject("Java");
        leaky.addSubject("DSA");
        leaky.getSubjects().clear();       // outsider wiped our private list!
        System.out.println("   Leaky subjects after outsider clear() = " + leaky.getSubjects());

        SafeCourse safe = new SafeCourse();
        safe.addSubject("Java");
        safe.addSubject("DSA");
        try {
            safe.getSubjects().add("Hack");
        } catch (UnsupportedOperationException e) {
            System.out.println("   Safe course blocked outsider -> UnsupportedOperationException");
        }
        System.out.println("   Safe subjects = " + safe.getSubjects());

        // ---------- PART H ----------
        System.out.println("\n===== PART H : record (modern short form) =====");
        Point p = new Point(3, 4);
        System.out.println("   " + p + "   x = " + p.x() + ", y = " + p.y());

        // ---------- PART I ----------
        System.out.println("\n===== PART I : packages in action =====");
        // java.lang is imported automatically: String, Math, System, Integer ...
        System.out.println("   Math (java.lang, no import needed) : " + Math.sqrt(49));
        System.out.println("   Static import max(3, 9)            : " + max(3, 9));

        // Same class name in two packages -> use fully qualified name for one:
        Date utilDate = new Date(0);                                  // imported: java.util.Date
        java.sql.Date sqlDate = java.sql.Date.valueOf("2026-12-08");  // full name: java.sql.Date
        System.out.println("   java.util.Date class : " + utilDate.getClass().getName());
        System.out.println("   java.sql.Date class  : " + sqlDate.getClass().getName());
        System.out.println("   Own class full name  : " + ba.getClass().getName()
                + "   (no package = default package)");

        System.out.println("\nDone. Read the notes and Q&A at the bottom of the file.");
    }

    // ================================================================
    // PART I : PACKAGES (NOTES)
    // ================================================================
    /*
     *  WHAT IS A PACKAGE?
     *    A package is a FOLDER for classes. It groups related classes.
     *    Like folders on your computer: Music/, Photos/, Documents/.
     *
     *  WHY PACKAGES?
     *    1. Organise code      : hundreds of classes need structure
     *    2. Avoid name clash   : college.Student and school.Student can both exist
     *    3. Access control     : "default" and "protected" work at package level
     *    4. Reuse              : import classes written by others
     *    5. Easy to find       : payment code is in the payment package
     *
     *  RULES
     *    - package statement is the FIRST line of code in the file
     *    - package name = folder path.  package college;  -> folder "college"
     *    - one public class per file, file name = class name
     *    - package names are lowercase by convention
     *    - class in the same package: no import needed
     *    - class in another package: import it or use its full name
     *    - java.lang is auto-imported
     *    - no package statement = "default package" (fine for practice,
     *      NOT used in real projects; also you cannot import from it)
     *
     *  ---------------------------------------------------------------
     *  USER-DEFINED PACKAGE EXAMPLE
     *  ---------------------------------------------------------------
     *  Folder layout:
     *      src/
     *      |-- college/
     *      |     |-- Student.java
     *      |-- school/
     *      |     |-- Student.java
     *      |-- Main.java
     *
     *  college/Student.java:
     *      package college;
     *      public class Student {
     *          public void print() { System.out.println("College student"); }
     *      }
     *
     *  school/Student.java:
     *      package school;
     *      public class Student {
     *          public void print() { System.out.println("School student"); }
     *      }
     *
     *  Main.java  (two Students, so we use FULL names):
     *      public class Main {
     *          public static void main(String[] args) {
     *              college.Student s1 = new college.Student();
     *              school.Student  s2 = new school.Student();
     *              s1.print();     // College student
     *              s2.print();     // School student
     *          }
     *      }
     *
     *  Or import one and use full name for the other:
     *      import college.Student;
     *      ...
     *      Student s1 = new Student();             // college.Student
     *      school.Student s2 = new school.Student();
     *
     *  Note: the class AND its methods must be public to be used from
     *  another package. A default (no modifier) class is invisible there.
     *
     *  Compile and run from the command line:
     *      javac -d out college/Student.java school/Student.java Main.java
     *      java -cp out Main
     *  (-d out puts the compiled .class files in folders matching the packages.)
     *
     *  ---------------------------------------------------------------
     *  IMPORT RULES
     *  ---------------------------------------------------------------
     *      import java.util.List;        // one class (clear, preferred)
     *      import java.util.*;           // all classes of java.util
     *      import static java.lang.Math.max;   // a static member
     *
     *    - * does NOT import sub-packages.
     *      import java.util.*;  does NOT give you java.util.concurrent.*
     *    - Two imports with the same class name -> compile error.
     *      Import one, use the full name for the other.
     *    - Imports cost nothing at runtime. They are only short names.
     *
     *  ---------------------------------------------------------------
     *  BUILT-IN PACKAGES YOU MUST KNOW
     *  ---------------------------------------------------------------
     *    java.lang               String, Math, Object, Integer, Thread, System
     *                            (auto-imported)
     *    java.util               ArrayList, HashMap, Scanner, Optional, Objects, Date
     *    java.util.function      Function, Predicate, Consumer, Supplier
     *    java.util.stream        Stream, Collectors
     *    java.util.concurrent    ExecutorService, ConcurrentHashMap, atomic.*
     *    java.io                 File, InputStream, BufferedReader (old I/O)
     *    java.nio.file           Files, Path, Paths (modern file handling)
     *    java.time               LocalDate, LocalDateTime, Duration (use this
     *                            instead of the old Date)
     *    java.math               BigDecimal, BigInteger
     *    java.net                URL, URI, HttpClient (java.net.http)
     *    java.sql                Connection, PreparedStatement (JDBC)
     *    javax.* / jakarta.*     enterprise APIs (new Spring Boot 3 uses
     *                            jakarta.*, older ones used javax.*)
     *
     *  ---------------------------------------------------------------
     *  HOW PACKAGES WORK IN A REAL (PRODUCTION) PROJECT
     *  ---------------------------------------------------------------
     *  1) Name = reverse of company domain + project + module:
     *         company site: dhanno.com   ->   com.dhanno.shop
     *     This keeps names unique worldwide, even if another company
     *     also has a class called OrderService.
     *
     *  2) Standard folder layout (Maven / Gradle):
     *         my-project/
     *         |-- pom.xml                 (build file)
     *         |-- src/main/java/          (your code)
     *         |     |-- com/dhanno/shop/
     *         |           |-- ShopApplication.java    (main class)
     *         |           |-- controller/    receives requests (API layer)
     *         |           |-- service/       business rules
     *         |           |-- repository/    talks to the database
     *         |           |-- model/         data classes (entities)
     *         |           |-- dto/           data sent in/out of the API
     *         |           |-- config/        settings
     *         |           |-- exception/     custom exceptions
     *         |           |-- util/          helper classes
     *         |-- src/main/resources/     (config files, not code)
     *         |-- src/test/java/          (tests, SAME package names)
     *
     *     Spring Boot projects look exactly like this. For now, just
     *     understand the idea: one package = one responsibility.
     *
     *  3) Flow of a request (layers):
     *         controller  ->  service  ->  repository  ->  database
     *     Each layer uses only the layer below it. Never the other way.
     *     Avoid circular dependency (package A uses B and B uses A).
     *
     *  4) Build and ship:
     *     Maven/Gradle compile your packages into .class files in folders,
     *     then pack them into a JAR file (a zip with .class files).
     *     Other projects add your JAR as a dependency and import from it.
     *     CLASSPATH = the list of folders/JARs where Java looks for classes.
     *
     *  5) Access modifiers + packages in real code:
     *       - Class used by others            -> public
     *       - Helper only used inside package -> default (package-private)
     *       - Fields                          -> private
     *       - Methods for subclasses          -> protected
     *     Test classes live in the SAME package so they can reach
     *     package-private code.
     *
     *  6) Tools like Lombok can write getters/setters for you:
     *         @Getter @Setter class Student { private String name; }
     *     (Needs a library. Learn to write them by hand first.)
     */
}

// ====================================================================
//  Classes below are normal top-level classes in the same file.
//  Only ONE public class is allowed per file (the one named like the file).
// ====================================================================

// PART B : NO encapsulation. Anyone can set any value.
class BadAccount {
    double balance;                    // not private -> unprotected
}

// PART D : GOOD encapsulation
class BankAccount {
    private final String accountNumber;     // final: set once, never changes
    private double balance;

    BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw must be positive");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance");
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    // "private" works per CLASS, not per object.
    // So here we can read other.balance directly.
    public boolean isRicherThan(BankAccount other) {
        return this.balance > other.balance;
    }

    // NOTE: for real money, use BigDecimal, not double (double has rounding errors).
}

// Student: private fields + getters/setters with rules.
// The class is final on purpose: the constructor calls setters, and a child
// class could override them (the constructor trap from the last lecture).
final class Student {
    private String name;
    private final int rollNumber;      // no setter -> read-only
    private int age;
    private String college;

    Student(String name, int rollNumber, int age, String college) {
        setName(name);
        this.rollNumber = rollNumber;
        setAge(age);
        this.college = college;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 1 || age > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120");
        }
        this.age = age;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    @Override
    public String toString() {
        return name + " | roll " + rollNumber + " | age " + age + " | " + college;
    }
}

// PART G : getter leaks the private list (BAD)
class LeakyCourse {
    private final List<String> subjects = new ArrayList<>();

    void addSubject(String s) {
        subjects.add(s);
    }

    List<String> getSubjects() {
        return subjects;               // BAD: gives away the real list
    }
}

// PART G : getter returns a copy (GOOD)
class SafeCourse {
    private final List<String> subjects = new ArrayList<>();

    void addSubject(String s) {
        if (s != null && !s.isBlank()) {
            subjects.add(s);
        }
    }

    List<String> getSubjects() {
        return List.copyOf(subjects);  // GOOD: unmodifiable copy
    }
}

// PART H : record = class with private final fields, getters (x(), y()),
// constructor, equals, hashCode and toString written by Java. (Java 16+)
record Point(int x, int y) { }

/*
 * ====================================================================
 *  PART H : READ-ONLY, WRITE-ONLY, IMMUTABLE, RECORD (NOTES)
 * ====================================================================
 *   Read-only class  : fields + only getters      (e.g. rollNumber above)
 *   Write-only class : fields + only setters      (rare, e.g. a password
 *                      setter with no getter)
 *   Immutable class  : final class, private final fields, no setters,
 *                      copy mutable inputs/outputs. (Fully explained in
 *                      the static + final file.)
 *   record           : the shortest way to make an immutable data class.
 *
 *   Getters returning a mutable object (List, Date, array) break
 *   encapsulation. Return a copy or an unmodifiable view.
 *      Date example:   return new Date(createdOn.getTime());
 *      List example:   return List.copyOf(list);
 *      Array example:  return arr.clone();
 *   (Better still: use java.time.LocalDate, which is immutable.)
 *
 *   Good style: do not write blind getters and setters for every field.
 *   Prefer meaningful methods: account.withdraw(100) is better than
 *   account.setBalance(account.getBalance() - 100). "Tell, don't ask."
 *
 * ====================================================================
 *  PART J : COMMON MISTAKES
 * ====================================================================
 *   1. Typo in constructor parameter:
 *          Student(String name, int rolNumber ...) { this.rollNumber = rollNumber; }
 *      The parameter is "rolNumber", so "rollNumber" on the right side is
 *      the FIELD itself. It assigns the field to itself and stays 0.
 *      Java does NOT warn you. Keep names identical and use this.x = x.
 *   2. Making fields public "just to make it work".
 *   3. Setters with no validation (then private means nothing).
 *   4. Getter returning the real List / Date / array (leak).
 *   5. Forgetting to make the class and method public when using it from
 *      another package (default access is invisible outside the package).
 *   6. Using import java.util.* and expecting java.util.concurrent to load.
 *   7. Two imports with the same class name (java.util.Date + java.sql.Date).
 *   8. Package name and folder name do not match.
 *   9. Using double for money. Use BigDecimal.
 *  10. Calling an overridable setter from a constructor.
 *
 * ====================================================================
 *  PART K : INTERVIEW QUESTIONS AND ANSWERS  (Java SDE)
 * ====================================================================
 *  Tip: say a 1-line answer first, then give a small example.
 *
 * --------------------------------------------------------------------
 *  LEVEL 1 : BASIC
 * --------------------------------------------------------------------
 *  Q1. What is encapsulation?
 *  A1. Wrapping data and methods in one class and hiding the data with
 *      private. Outside code uses public methods (getters/setters).
 *
 *  Q2. How do you achieve encapsulation in Java?
 *  A2. Private variables + public getters/setters + validation inside them.
 *
 *  Q3. What are the benefits?
 *  A3. Data safety, validation in one place, flexibility to change
 *      internals, easier maintenance, read-only/write-only control.
 *
 *  Q4. Name the four access modifiers.
 *  A4. private, default (package-private), protected, public.
 *
 *  Q5. What is the default access modifier?
 *  A5. When you write no modifier. It allows access in the same package only.
 *
 *  Q6. What is a getter and a setter?
 *  A6. Getter reads a private field. Setter changes it (usually checks
 *      the value first). Naming: getName(), setName(), isActive() for boolean.
 *
 *  Q7. What is a package? Why do we use it?
 *  A7. A folder-like group of related classes. Used to organise code,
 *      avoid name clashes, control access and allow reuse.
 *
 *  Q8. Which package is imported automatically?
 *  A8. java.lang (String, Math, System, Object, Integer, Thread ...).
 *
 *  Q9. How do you use a class from another package?
 *  A9. import packageName.ClassName;  or use the full name in the code.
 *
 *  Q10. Can we make a class private?
 *  A10. A top-level class cannot. Only public or default. A nested
 *       (inner) class can be private.
 *
 * --------------------------------------------------------------------
 *  LEVEL 2 : INTERMEDIATE
 * --------------------------------------------------------------------
 *  Q11. Difference between protected and default?
 *  A11. Default: same package only. Protected: same package PLUS
 *       subclasses in other packages (through inheritance).
 *
 *  Q12. Can a subclass in another package access a protected member?
 *  A12. Yes, but only through inheritance, i.e. using the member on
 *       'this' or on an object of the subclass itself. It cannot read
 *       it through a plain parent-class reference.
 *
 *  Q13. Encapsulation vs abstraction?
 *  A13. Encapsulation protects data (private + methods).
 *       Abstraction hides implementation and shows only the needed
 *       behaviour (abstract class, interface). See PART F.
 *
 *  Q14. If all fields are private with public getters and setters, is
 *       the class truly encapsulated?
 *  A14. Not always. If setters have no rules, anyone can still set any
 *       value, so the class only LOOKS encapsulated. Real encapsulation
 *       means controlling how data changes, with validation and
 *       meaningful methods like withdraw().
 *
 *  Q15. Can we have encapsulation without getters and setters?
 *  A15. Yes. Private fields with only behaviour methods (deposit,
 *       withdraw) is even better. Getters/setters are just one way.
 *
 *  Q16. Does private work per object or per class?
 *  A16. Per CLASS. A method can read the private field of another object
 *       of the same class (other.balance in isRicherThan).
 *
 *  Q17. Can the outer class see private members of its inner class?
 *  A17. Yes. The outer class and its nested classes can see each
 *       other's private members.
 *
 *  Q18. How do you stop a getter from leaking a List or Date?
 *  A18. Return a copy (List.copyOf, new Date(d.getTime()), arr.clone())
 *       or an unmodifiable view (Collections.unmodifiableList).
 *
 *  Q19. Why should the constructor also validate?
 *  A19. Otherwise an object can be created in a bad state, and setters
 *       would not help. Validate in constructor too.
 *
 *  Q20. What is the use of a private constructor?
 *  A20. Singleton, utility classes (all static methods), factory
 *       methods, and builder pattern.
 *
 *  Q21. What happens with import java.util.*; and java.util.concurrent?
 *  A21. * does not include sub-packages. Import java.util.concurrent.*
 *       separately.
 *
 *  Q22. Two packages have a class with the same name (Date in java.util
 *       and java.sql). How do you use both?
 *  A22. Import one and write the full name of the other:
 *       java.sql.Date d = new java.sql.Date(...);
 *
 *  Q23. Can I import a class from the default package?
 *  A23. No. Classes without a package statement cannot be imported from
 *       a named package. That is why real projects always use packages.
 *
 *  Q24. Does importing many classes make the program slower?
 *  A24. No. Import only gives short names at compile time. Nothing is
 *       loaded because of an import.
 *
 *  Q25. What is a static import?
 *  A25. import static java.lang.Math.max; lets you write max(a, b)
 *       instead of Math.max(a, b). Do not overuse it, it hurts readability.
 *
 * --------------------------------------------------------------------
 *  LEVEL 3 : "WHAT IS THE OUTPUT / WHAT IS THE ERROR?"
 * --------------------------------------------------------------------
 *  Q26.
 *      class Student {
 *          private int rollNumber;
 *          Student(int rolNumber) { this.rollNumber = rollNumber; }
 *          int get() { return rollNumber; }
 *      }
 *      System.out.println(new Student(127).get());
 *  A26. 0. The right side is the field itself (typo in parameter name).
 *
 *  Q27.
 *      class A { private int x = 5; }
 *      class B { void f() { A a = new A(); System.out.println(a.x); } }
 *  A27. Compile error: x has private access in A. (Two different
 *       top-level classes, same file does not matter.)
 *
 *  Q28.
 *      class A { private int x = 5;
 *                boolean same(A o) { return this.x == o.x; } }
 *  A28. Compiles and works. Private is per class.
 *
 *  Q29.
 *      class Course { private List<String> list = new ArrayList<>();
 *                     List<String> get() { return list; } }
 *      Course c = new Course();
 *      c.get().add("Java");
 *      System.out.println(c.get().size());
 *  A29. 1. The getter gave away the real list, so outsiders can modify it.
 *
 *  Q30.
 *      package a;  public class P { protected void hi() { } }
 *      package b;  import a.P;
 *                  public class Q { void f() { new P().hi(); } }
 *  A30. Compile error. Q is not a subclass of P, and it is in another
 *       package, so protected is not visible.
 *
 *  Q31. In the same situation, but  class Q extends P  and
 *       void f() { hi(); }  does it compile?
 *  A31. Yes. A subclass can use it through inheritance.
 *       (But  new P().hi();  inside Q is still an error.)
 *
 * --------------------------------------------------------------------
 *  LEVEL 4 : ADVANCED / DESIGN
 * --------------------------------------------------------------------
 *  Q32. Why are blind getters/setters for every field called an
 *       anti-pattern ("anemic model")?
 *  A32. They expose all the data, so the object has no behaviour and
 *       the rules end up scattered in other classes. Prefer methods
 *       that carry business meaning (withdraw, transfer, markPaid).
 *
 *  Q33. How does encapsulation help in a large team project?
 *  A33. Teams depend only on the public methods (the contract). One
 *       team can change the inside freely without breaking others.
 *
 *  Q34. Is reflection able to break private? How to protect?
 *  A34. Yes, setAccessible(true) can read private fields of classes on
 *       the classpath. In modern Java, modules (JPMS) can block this
 *       "deep reflection" into other modules. So private is a design
 *       rule, not a security wall. Never keep secrets safe only
 *       "because they are private".
 *
 *  Q35. How is an immutable class related to encapsulation?
 *  A35. It is the strongest form: state is set once in the constructor
 *       and can never change. Also thread-safe automatically.
 *
 *  Q36. Why should packages be named with reverse domain?
 *  A36. It keeps names unique worldwide, so libraries from different
 *       companies never clash (com.google..., org.apache...).
 *
 *  Q37. Explain layered packages in a backend project.
 *  A37. controller (API) -> service (business rules) -> repository
 *       (database). Each layer talks only to the one below. Models/DTOs
 *       carry data. This keeps code easy to test and change.
 *
 *  Q38. What is package-private good for in production?
 *  A38. Hide helper classes so only the package's public classes are
 *       the "API". Fewer public classes = fewer things to maintain.
 *
 *  Q39. What is a JAR file and the classpath?
 *  A39. JAR = zip of compiled classes (in package folders). Classpath =
 *       the list of folders and JARs where JVM looks for classes.
 *
 *  Q40. javax vs jakarta?
 *  A40. Enterprise Java APIs moved from javax.* to jakarta.* (Jakarta
 *       EE 9+). Spring Boot 3+ uses jakarta.*.
 *
 * --------------------------------------------------------------------
 *  CODING TASKS COMPANIES GIVE (practice without looking)
 * --------------------------------------------------------------------
 *  T1. BankAccount with deposit, withdraw, getBalance, and a transfer()
 *      method between two accounts. Throw errors for bad input.
 *  T2. Student with validation (age 1-120, name not empty) and a
 *      read-only roll number.
 *  T3. Make an immutable Employee class that has a List<String> skills
 *      and a LocalDate joiningDate.
 *  T4. Fix a class whose getter leaks a List and a Date.
 *  T5. Create two packages (college, school) each with Student.
 *      Use both in one Main class.
 *  T6. Design the package structure for an e-commerce app
 *      (users, products, orders, payments).
 *
 * --------------------------------------------------------------------
 *  LAST-MINUTE REVISION
 * --------------------------------------------------------------------
 *   - Encapsulation = private fields + public methods + validation
 *   - Order: private < default < protected < public
 *   - Top-level class: public or default only
 *   - private is per CLASS, not per object
 *   - Getters must not return the real List/Date/array
 *   - Encapsulation = protect data. Abstraction = hide implementation
 *   - package = folder; first line of file; lowercase; reverse domain
 *   - java.lang auto imported; * does not include sub-packages
 *   - Same class name in two packages: import one, full name for the other
 *   - Real projects: com.company.app.{controller, service, repository, model}
 *   - Same parameter and field name + this.x = x. A typo = silent bug
 *   - Money -> BigDecimal, dates -> java.time
 * ====================================================================
 */