/*
 ============================================================
  LEC 12: INTRO TO OOP - Classes & Objects (Foundation)
 ============================================================
  Run:  javac Lec12Oops.java
        java Lec12Oops

  TOPICS (in order):
   1. Traditional (Procedural) vs OOP
   2. Problems with the procedural approach
   3. Representing the real world in code
   4. What is a Class?
   5. Class = User-defined data type
   6. Creating Objects
   7. Compile time vs Run time
   8. Characteristics of Objects (state + behaviour)
   9. Naming conventions
  10. Representing behaviours (methods)
  11. Non-physical objects
  12. First Class & Object
  13. Role of the Main class
 ============================================================
*/

public class Lec12Oops {

    // ========================================================
    // 1. PROCEDURAL vs OOP
    // --------------------------------------------------------
    // Procedural : program = list of steps/functions. Data and
    //              functions are SEPARATE.   (C language style)
    // OOP        : program = objects. Data and functions live
    //              TOGETHER inside an object. (Java style)
    //
    // 2. PROBLEMS WITH PROCEDURAL (see main, "PROCEDURAL WAY")
    //   - Data of one student is scattered in many arrays.
    //   - Easy to mix up / lose connection (name[0] with age[0]).
    //   - Adding a new property (e.g. college) = change everywhere.
    //   - Hard to manage when program becomes big.
    //   - Does not look like the real world.
    //
    // 3. REPRESENTING THE REAL WORLD
    //   Real world is full of things (objects): Student, Car,
    //   Bank Account. Every thing has:
    //      - properties  (what it HAS)  -> variables
    //      - behaviours  (what it DOES) -> methods
    //   OOP lets us copy this idea directly into code.
    // ========================================================


    // ========================================================
    // 4. WHAT IS A CLASS?
    // --------------------------------------------------------
    // Class = blueprint / template / design of an object.
    // It does not take real memory by itself. It only says
    // "every Student will have these properties and behaviours".
    // Ex: Car design (class) vs actual cars on road (objects).
    //
    // 5. USER-DEFINED DATA TYPE
    // --------------------------------------------------------
    // Java gives built-in types: int, char, boolean...
    // With a class, WE create our own type: Student.
    //      int     x  = 10;            // built-in type
    //      Student s1 = new Student(); // our own type
    // ========================================================
    static class Student {

        // 8. CHARACTERISTICS OF OBJECT (state / properties / fields)
        String name;
        int age;
        int rollNo;
        String college;

        // 10. BEHAVIOUR (what the object can DO) = methods
        void markAttendance() {
            System.out.println("Attendance marked for " + name);
        }

        void print() {
            System.out.println(name + " " + age + " " + rollNo + " " + college);
        }
    }


    // ========================================================
    // 11. NON-PHYSICAL OBJECTS
    // --------------------------------------------------------
    // Objects need not be things you can touch.
    // BankAccount, Order, Message, Payment, Ticket are all
    // objects in software, but you cannot hold them.
    // ========================================================
    static class BankAccount {
        String holderName;      // state
        int balance;

        void deposit(int amount) {      // behaviour
            balance = balance + amount;
            System.out.println(holderName + " deposited " + amount);
        }

        void showBalance() {            // behaviour
            System.out.println(holderName + " balance = " + balance);
        }
    }


    // ========================================================
    // 13. ROLE OF THE MAIN METHOD / MAIN CLASS
    // --------------------------------------------------------
    // JVM starts the program from here. No main = no start.
    //
    //   public static void main(String[] args)
    //
    //   public  -> JVM (outside our class) must be able to call it
    //   static  -> JVM calls it WITHOUT creating an object
    //   void    -> returns nothing
    //   main    -> fixed name JVM looks for
    //   String[] args -> command-line inputs
    //
    // The class holding main is the "Main class". File name must
    // match its name when it is public (Lec12Oops.java).
    // Usually: other classes = blueprints, main = where we CREATE
    // objects and make them work.
    // ========================================================
    public static void main(String[] args) {

        // ----------------------------------------------------
        // PROCEDURAL WAY (problem demo)
        // Data of 2 students is spread in separate arrays.
        // ----------------------------------------------------
        String[] names = {"Abhay", "Ravi"};
        int[] ages = {21, 22};
        int[] rollNos = {101, 102};
        System.out.println("Procedural: " + names[0] + " " + ages[0] + " " + rollNos[0]);
        // Nothing ties these arrays together. If one array is
        // reordered, student data gets mixed up.


        // ----------------------------------------------------
        // OOP WAY
        // 6. CREATING OBJECTS
        // ----------------------------------------------------
        // Student s1;           -> only a reference (remote control),
        //                          no object yet
        // s1 = new Student();   -> 'new' makes the real object in
        //                          memory, s1 points to it
        // Both lines can be joined: Student s1 = new Student();
        //
        // 12. FIRST CLASS & OBJECT
        Student s1;
        s1 = new Student();

        s1.name = "Abhay";            // object.property = value
        s1.age = 21;
        s1.rollNo = 101;
        s1.college = "IES UNIVERSITY";
        s1.markAttendance();          // object.method()
        s1.print();

        // Same class, 2nd object: each object has its OWN data
        Student s2 = new Student();
        s2.name = "Ravi";
        s2.age = 22;
        s2.rollNo = 102;
        s2.college = "IES UNIVERSITY";
        System.out.println(s1.name);  // still Abhay, not affected by s2
        s2.markAttendance();
        s2.print();

        // Non-physical object
        BankAccount acc = new BankAccount();
        acc.holderName = "Abhay";
        acc.deposit(5000);
        acc.showBalance();
    }
}

/*
 ============================================================
  7. COMPILE TIME vs RUN TIME
 ============================================================
  Compile time : when 'javac' reads your code (before running).
     - Checks syntax and types. Errors here = red errors.
     - Class is a compile-time idea: javac reads the blueprint
       and makes Student.class.
     Ex error: missing ';'   |   int x = "hello";

  Run time : when 'java' actually runs the program.
     - Objects are created now ('new' gives memory at run time).
     - Object is a run-time thing.
     Ex error: 10 / 0  -> ArithmeticException

  In one line:  CLASS -> compile time,  OBJECT -> run time.

 ============================================================
  9. NAMING CONVENTIONS IN JAVA
 ============================================================
  Class     -> PascalCase (first letter of each word capital)
                Student, BankAccount, Human
  Method    -> camelCase (first word small, next words capital)
                markAttendance(), showBalance()
  Variable  -> camelCase
                rollNo, holderName
  Constant  -> UPPER_CASE   (MAX_AGE)

  (Your old code had 'student' and 'lec12oops' -> better:
   'Student' and 'Lec12Oops'.)

 ============================================================
  QUICK RECAP
 ============================================================
  Procedural : data + functions separate, messy for big programs
  OOP        : data + functions together inside objects
  Class      : blueprint, our own data type
  Object     : real thing made from class using 'new'
  Object has : properties (variables) + behaviours (methods)
  Non-physical objects: BankAccount, Order, Message
  main       : starting point of the program
 ============================================================
*/

/*
 ============================================================
  COMPILE TIME vs RUN TIME  (simple)
 ============================================================
  Compile time : javac checks syntax & types BEFORE running.
     Ex errors : missing ;  |  int x = "hi";  |  private access
     Ex feature: method OVERLOADING resolved here.

  Run time     : program is actually running (java command).
     Ex errors : ArithmeticException (10/0),
                 NullPointerException, ArrayIndexOutOfBounds
     Ex feature: method OVERRIDING resolved here.

  Is Java 100% object-oriented? NO, "almost".
     Reason: primitives (int, char, boolean) are not objects,
             and static members don't need objects.
     (Wrapper classes Integer, Character make them objects.)

  4 PILLARS OF OOP (interview favourite):
     1. Encapsulation  - wrap data, hide it
     2. Inheritance    - reuse parent code
     3. Polymorphism   - one name, many forms
     4. Abstraction    - hide "how", show "what"
 ============================================================
*/


