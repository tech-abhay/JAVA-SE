/*
 * ============================================================
 *  LECTURE 17 (P3) : ABSTRACTION
 *  File name must be: lec17Abstractions.java
 *  Run: javac lec17Abstractions.java  ->  java lec17Abstractions
 * ============================================================
 *
 *  TOPICS:
 *   1. What is abstraction in Java
 *   2. Types of abstraction (partial and full)
 *   3. Low level vs High level
 *   4. Abstract classes explained (rules)
 *   5. Abstract class vs Interface  (interview favourite)
 *   6. Abstraction vs Encapsulation
 */

public class lec17Abstractions {

    // ========================================================
    // 1. WHAT IS ABSTRACTION?
    // ========================================================
    // Show WHAT an object does, hide HOW it does it.
    // Real life: you press the accelerator, you don't see fuel injection.
    //
    // 2. TYPES OF ABSTRACTION
    //   a) Partial abstraction (0 to 100%) : abstract class
    //        some methods have body, some are abstract.
    //   b) Full abstraction (100%)         : interface
    //        only the contract (plus default/static helpers).
    //
    // 3. LOW LEVEL vs HIGH LEVEL
    //   LOW LEVEL  = concrete classes + main class
    //                (the real details: FuelCar, ElectricCar, main method)
    //   HIGH LEVEL = abstract classes + interfaces
    //                (the idea only: Car, Drawable, Payment)
    //   Good design: write your logic against HIGH level types,
    //   plug in LOW level classes at the end.
    // ========================================================

    // ========================================================
    // 4. ABSTRACT CLASS
    // ========================================================
    // - Declared with 'abstract'. Object cannot be created:  new Car()  -> ERROR
    // - Can have abstract methods (no body) AND normal methods.
    // - Can have fields and constructors (runs through super(...) of child).
    // - Child must implement ALL abstract methods, else child is abstract too.
    // - Illegal with abstract: final, private, static (on the method).
    // ========================================================
    static abstract class Car {
        protected String model;

        Car(String model) {
            this.model = model;
        }

        void start() {                                   // concrete: shared by all cars
            System.out.println("  " + model + " Car Started!");
        }

        abstract void accelerate();                      // each car does it differently
        abstract void brake();
    }

    // ---- LOW LEVEL: concrete classes ----
    static class FuelCar extends Car {
        FuelCar(String model) { super(model); }

        @Override
        void accelerate() { System.out.println("  Fuel Car is Accelerating"); }

        @Override
        void brake()      { System.out.println("  Fuel car is Stopping"); }
    }

    static class ElectricCar extends Car {
        ElectricCar(String model) { super(model); }

        @Override
        void accelerate() { System.out.println("  Electric Car is Accelerating"); }

        @Override
        void brake()      { System.out.println("  Electric Car is Braking"); }
    }

    // ---- HIGH LEVEL logic: works with ANY Car, even future ones ----
    static void testDrive(Car car) {
        car.start();
        car.accelerate();
        car.brake();
    }

    // ========================================================
    // 6. ABSTRACTION vs ENCAPSULATION
    // ========================================================
    // ENCAPSULATION: wrap data + methods in one unit and PROTECT the data
    //                (private fields, public getters/setters, validation).
    //                Goal: data safety.     Tool: access modifiers.
    // ABSTRACTION  : hide complexity, expose only the essential idea.
    //                Goal: simplicity.      Tool: abstract class, interface.
    //
    // Example: a bank ATM.
    //   Abstraction  -> you see "withdraw()", not the internal bank servers.
    //   Encapsulation -> your balance is private; only validated methods change it.
    // ========================================================
    static class BankAccount {
        private double balance;                          // hidden data

        void deposit(double amount) {
            if (amount > 0) {                            // validation protects the data
                balance += amount;
            }
        }

        boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }

        double getBalance() {
            return balance;
        }
    }

    // ========================================================
    // MAIN  (this is also a LOW LEVEL piece of code)
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== 4. Abstract class in action =====");
        // Car c = new Car("x");                // COMPILE ERROR: abstract
        Car car = new ElectricCar("Tesla");
        car.start();
        car.accelerate();
        car.brake();
        Car car2 = new FuelCar("Honda");
        car2.start();
        car2.accelerate();
        car2.brake();

        System.out.println("\n===== High level function with any Car =====");
        testDrive(new FuelCar("Maruti"));
        testDrive(new ElectricCar("Nexon EV"));

        System.out.println("\n===== Anonymous child of an abstract class =====");
        Car quick = new Car("Prototype") {               // implement on the spot
            @Override
            void accelerate() { System.out.println("  Prototype accelerates"); }

            @Override
            void brake()      { System.out.println("  Prototype brakes"); }
        };
        testDrive(quick);

        System.out.println("\n===== 6. Encapsulation example =====");
        BankAccount acc = new BankAccount();
        acc.deposit(1000);
        System.out.println("  Withdraw 400 ok? " + acc.withdraw(400));
        System.out.println("  Withdraw 900 ok? " + acc.withdraw(900));   // blocked
        System.out.println("  Balance = " + acc.getBalance());
        // acc.balance = 999999;                // COMPILE ERROR: private, data is protected
    }
}

/*
 * ============================================================
 *  5. ABSTRACT CLASS vs INTERFACE   (INTERVIEW FAVOURITE)
 * ============================================================
 *  Feature             Abstract class                Interface
 *  ------------------  ----------------------------  ----------------------------
 *  Keyword             extends                       implements
 *  Parents allowed     only ONE class                MANY interfaces
 *  Methods             abstract + normal             abstract + default + static
 *  Variables           any type                      public static final only
 *  Constructor         yes                           no
 *  Object creation     no                            no
 *  Abstraction level   partial (0-100%)              full (100%)
 *  Use when            related classes (IS-A) that   unrelated classes need the same
 *                      share code and state          ability (Drawable, Runnable)
 *
 *  ABSTRACTION vs ENCAPSULATION (one line each)
 *   Abstraction  = hiding complexity (what, not how)  -> abstract class / interface.
 *   Encapsulation = hiding data (private + getters)   -> access modifiers.
 *
 *  NOTE ON YOUR CODE: your lec17Abstractions.java and lec17Interface.java
 *  both defined top-level Car, fuelCar and electricCar. In one folder that
 *  gives "duplicate class" errors. Here they are nested static classes, and
 *  class names start with a capital letter (FuelCar, ElectricCar).
 *
 *  SUMMARY
 *   - Abstraction: show WHAT, hide HOW.
 *   - Abstract class: partial abstraction, can hold state and constructors.
 *   - Interface: full abstraction, contract, many allowed.
 *   - Low level: concrete classes + main.  High level: abstract + interface.
 *   - Depend on high level types (Car), not on concrete classes (FuelCar).
 *
 *  PRACTICE:
 *   1. Make abstract class Shape with abstract area(); add Circle, Rectangle.
 *      Write a method printArea(Shape s) that works for both.
 *   2. Add a method 'fuelType()' in Car as abstract. What error shows in
 *      FuelCar and ElectricCar? Fix it.
 *   3. Try to create 'abstract final void x();'. Read the compiler error.
 *   4. Add a second constructor in BankAccount that sets opening balance.
 *   5. Explain in 2 lines when you would choose abstract class over interface.
 * ============================================================
 */