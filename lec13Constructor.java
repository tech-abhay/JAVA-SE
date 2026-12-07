/*
 ============================================================
  LEC 13: CONSTRUCTORS IN JAVA (Notes + Code)
 ============================================================
  Run:  javac Lec13Constructor.java
        java Lec13Constructor

  TOPICS:
   1. What is a constructor & why it exists
   2. Rules of a constructor
   3. Default constructor (compiler generates it)
   4. Parameterized constructor
   5. Constructor overloading
   6. 'this' keyword (removes confusion)
   7. Constructor chaining  -> this(...)
   8. Can we call a constructor manually?
 ============================================================
*/

public class lec13Constructor {

    // ========================================================
    // 1. WHAT & WHY
    // --------------------------------------------------------
    // Constructor = special method that runs AUTOMATICALLY when
    //               an object is created with 'new'.
    // Why? To give the object its starting values (initialize it).
    //
    // Without it:  s1.name = "Abhay"; s1.age = 21; ... (many lines,
    //              easy to forget one).
    // With it:     new Student("Abhay", 21, 101, "IESU");  (one line)
    //
    // 2. RULES
    //   1) Same name as the class
    //   2) No return type, not even void
    //   3) Can be overloaded
    //   4) Runs automatically during object creation
    //   5) Used to initialize the object
    // ========================================================


    // ========================================================
    // 3. DEFAULT CONSTRUCTOR
    // --------------------------------------------------------
    // If you write NO constructor, the compiler adds an empty one:
    //        Car() { }
    // So "new Car()" works. Fields get default values:
    //   int -> 0 | boolean -> false | String/objects -> null
    // ========================================================
    static class Car {
        String color;
        int speed;
        // no constructor written -> compiler gives Car() { }
    }

    // !! IMPORTANT TRAP !!
    // The moment YOU write any constructor, the compiler does NOT
    // add the default one. Then "new Student()" gives an error
    // unless you write Student() yourself.
    // (This is what happened in your class: only 3-arg constructor.)


    // ========================================================
    // 4. PARAMETERIZED CONSTRUCTOR  +  6. this KEYWORD
    // --------------------------------------------------------
    // Parameterized = constructor that takes values.
    //
    // this = the current object.
    // Problem: parameter name and field name are the same.
    //    name = name;        // WRONG: parameter assigned to itself,
    //                        // field stays null
    //    this.name = name;   // RIGHT: this.name = field, name = parameter
    // ========================================================
    static class Pen {
        String brand;
        int price;

        Pen(String brand, int price) {
            this.brand = brand;      // field = parameter
            this.price = price;
        }
    }

    static class PenWrong {
        String brand;
        PenWrong(String brand) {
            brand = brand;           // no 'this' -> field NOT set (null)
        }
    }


    // ========================================================
    // 5. CONSTRUCTOR OVERLOADING
    // --------------------------------------------------------
    // Many constructors in one class, same name, DIFFERENT
    // parameters (number or type). Java picks the one matching
    // the values you pass in new.
    //
    // 7. CONSTRUCTOR CHAINING
    // --------------------------------------------------------
    // One constructor calls another of the SAME class using this(...)
    // Why? Avoid repeating code; the full constructor does the work,
    // smaller ones just give default values.
    //
    // Rules:
    //  - this(...) must be the FIRST line of the constructor
    //  - Cannot make a loop (A calls B and B calls A) -> error
    //
    // Chain here:
    //   Student()  -> Student(name) -> Student(name,age)
    //     -> Student(name,age,roll) -> Student(name,age,roll,college)
    // ========================================================
    static class Student {
        String name;            // instance variables (live in HEAP)
        int age;
        int rollNo;
        String college;

        Student() {
            this("Unknown");                       // calls 1-arg
            System.out.println("I am in first constructor");
        }

        Student(String name) {
            this(name, 0);                         // calls 2-arg
            System.out.println("I am in second constructor");
        }

        Student(String name, int age) {
            this(name, age, 0);                    // calls 3-arg
            System.out.println("I am in third constructor");
        }

        Student(String name, int age, int rollNo) {
            this(name, age, rollNo, "Unknown");    // calls 4-arg
            System.out.println("I am in fourth constructor");
        }

        Student(String name, int age, int rollNo, String college) {
            this.name = name;                      // real work happens here
            this.age = age;
            this.rollNo = rollNo;
            this.college = college;
            System.out.println("I am in fifth (main) constructor");
        }

        void print() {
            System.out.println(name + " " + age + " " + rollNo + " " + college);
        }
    }


    public static void main(String[] args) {

        System.out.println("--- Default constructor ---");
        Car c = new Car();
        System.out.println(c.color + " " + c.speed);      // null 0

        System.out.println("\n--- Parameterized + this ---");
        Pen p = new Pen("Reynolds", 10);
        System.out.println(p.brand + " " + p.price);      // Reynolds 10

        PenWrong pw = new PenWrong("Cello");
        System.out.println(pw.brand);                     // null  (bug!)

        System.out.println("\n--- Overloading + Chaining ---");
        // Java chooses constructor by what you pass:
        Student s1 = new Student();                       // 0 values
        s1.print();                                       // Unknown 0 0 Unknown
        // Print order shows: fifth, fourth, third, second, first.
        // Why? Each constructor first runs this(...), so the LAST one
        // in the chain finishes first and the call comes back up.

        Student s2 = new Student("Aditya");
        Student s3 = new Student("Rohit", 28);
        Student s4 = new Student("Rohan", 30, 103);
        Student s5 = new Student("Mohan", 31, 104, "IIT Bombay");
        s5.print();                                       // Mohan 31 104 IIT Bombay

        // 8. CAN WE CALL A CONSTRUCTOR MANUALLY?
        // NO. Not like a normal method:
        //     s1.Student();          // ERROR
        // A constructor runs only (a) with 'new', or
        // (b) from another constructor of the same class using this(...).
    }
}

/*
 ============================================================
  EXTRA FROM YOUR NOTES
 ============================================================
  Local variables (inside methods)  -> STACK memory
  Instance variables / objects      -> HEAP memory
  'new' creates the object in heap; s1 (reference) sits in stack
  and points to it.

  Instance variable = data of each object   (name, age)
  Instance method   = behaviour of an object (markAttendance())

  NAMING: variable 'College' -> should be 'college' (camelCase)

 ============================================================
  QUICK RECAP
 ============================================================
  Constructor     : auto-runs on 'new', initializes the object
  Rules           : class name, no return type, overloadable
  Default         : compiler gives it ONLY if you write none
  Parameterized   : takes values -> sets fields
  this.name       : field;  name : parameter
  Overloading     : same name, different parameters
  this(...)       : call another constructor, must be 1st line
  Manual call     : not possible (only new or this(...))
 ============================================================
*/