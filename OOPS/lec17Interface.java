/*
 * ============================================================
 *  LECTURE 17 (P2) : INTERFACES
 *  File name must be: lec17Interface.java
 *  Run: javac lec17Interface.java  ->  java lec17Interface
 * ============================================================
 *
 *  TOPICS:
 *   1. What is an interface (contract)
 *   2. implements and @Override
 *   3. Interface reference = polymorphism
 *   4. default method, static method, constants
 *   5. One class, many interfaces
 *   6. Interface extends interface
 *   7. Naming convention and a common mistake (duplicate class names)
 */

public class lec17Interface {

    // ========================================================
    // 1. WHAT IS AN INTERFACE?
    // ========================================================
    // A contract: "any class that implements me MUST provide these methods".
    // It says WHAT can be done, not HOW.
    //
    // Rules:
    //   - Methods are public abstract automatically (no body).
    //   - default / static methods can have a body (Java 8+).
    //   - Variables are public static final (constants).
    //   - No object creation (new Car() is an error), no constructor.
    //   - A class uses 'implements' and can implement MANY interfaces.
    // ========================================================
    interface Car {
        int MAX_SPEED = 200;                       // constant: public static final

        void start();
        void accelerate();
        void brake();

        default void honk() {                      // default method: has a body
            System.out.println("  Beep beep!");
        }

        static void rules() {                      // static method: call as Car.rules()
            System.out.println("  Every Car must start, accelerate and brake");
        }
    }

    // ========================================================
    // 2. implements
    // ========================================================
    // The class MUST implement all abstract methods, and the methods MUST
    // be public (because interface methods are public, you can't reduce access).
    // ========================================================
    static class FuelCar implements Car, Refuelable {
        @Override
        public void start()      { System.out.println("  Fuel Car has Started!"); }

        @Override
        public void accelerate() { System.out.println("  Fuel Car is Accelerating"); }

        @Override
        public void brake()      { System.out.println("  Fuel car is Stopping"); }

        @Override
        public void refuel()     { System.out.println("  Fuel Car is refuelling at the petrol pump"); }
    }

    static class ElectricCar implements Car, Chargeable {
        @Override
        public void start()      { System.out.println("  Electric car is Started!"); }

        @Override
        public void accelerate() { System.out.println("  Electric Car is Accelerating"); }

        @Override
        public void brake()      { System.out.println("  Electric Car is Braking"); }

        @Override
        public void honk()       { System.out.println("  Electric car goes: soft beep"); }  // optional override

        @Override
        public void charge()     { System.out.println("  Electric Car is charging"); }
    }

    // ========================================================
    // 5. ONE CLASS, MANY INTERFACES
    // ========================================================
    // Extra abilities are separate interfaces. A class picks what it needs.
    // (Java doesn't allow multiple parent CLASSES, but allows multiple interfaces.)
    // ========================================================
    interface Chargeable { void charge(); }
    interface Refuelable { void refuel(); }

    // ========================================================
    // 6. INTERFACE EXTENDS INTERFACE
    // ========================================================
    // SelfDriving gets start/accelerate/brake from Car AND adds autoPilot().
    // A class implementing SelfDriving must implement ALL four methods.
    // ========================================================
    interface SelfDriving extends Car {
        void autoPilot();
    }

    static class SmartCar implements SelfDriving, Chargeable {
        @Override public void start()      { System.out.println("  Smart car started"); }
        @Override public void accelerate() { System.out.println("  Smart car accelerating"); }
        @Override public void brake()      { System.out.println("  Smart car braking"); }
        @Override public void autoPilot()  { System.out.println("  Smart car driving itself"); }
        @Override public void charge()     { System.out.println("  Smart car charging"); }
    }

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== 3. Interface reference (polymorphism) =====");
        // Car car = new Car();                 // COMPILE ERROR: interface can't be instantiated
        Car car = new ElectricCar();            // interface reference -> implementing object
        car.start();
        car.brake();
        car.accelerate();

        Car car2 = new FuelCar();
        car2.start();
        car2.accelerate();
        car2.brake();

        System.out.println("\n===== One loop, many cars =====");
        Car[] cars = { new FuelCar(), new ElectricCar(), new SmartCar() };
        for (Car c : cars) {
            c.start();
            c.accelerate();
            c.brake();
            System.out.println("  --");
        }

        System.out.println("\n===== 4. default, static, constant =====");
        car2.honk();                            // default method used as it is
        car.honk();                             // overridden default
        Car.rules();                            // static method: call on the interface name
        System.out.println("  MAX_SPEED = " + Car.MAX_SPEED);

        System.out.println("\n===== 5. Extra abilities with instanceof =====");
        for (Car c : cars) {
            if (c instanceof Chargeable) {
                ((Chargeable) c).charge();
            }
            if (c instanceof Refuelable) {
                ((Refuelable) c).refuel();
            }
        }

        System.out.println("\n===== 6. Interface extends interface =====");
        SelfDriving sd = new SmartCar();
        sd.start();
        sd.autoPilot();
    }
}

/*
 * ============================================================
 *  7. IMPORTANT NOTES ON YOUR CODE
 * ============================================================
 *  a) Naming: class names start with a CAPITAL letter in Java:
 *       electricCar -> ElectricCar,  fuelCar -> FuelCar
 *     (variables and methods start lowercase: car, start()).
 *
 *  b) DUPLICATE CLASS TROUBLE: in your lec17Interface.java and
 *     lec17Abstractions.java you wrote top-level classes named Car,
 *     fuelCar and electricCar in BOTH files. When both files are in the
 *     same folder (default package), the compiler reports
 *     "duplicate class: Car" and VS Code shows red errors.
 *     FIX: put the helper classes INSIDE the main class as 'static class'
 *     (as done in this file), or rename them, or use packages.
 *
 *  SUMMARY
 *   - interface = contract (100% abstraction): what, not how.
 *   - implements; methods must be public; all abstract methods required.
 *   - default (body, optional override), static (call on interface name),
 *     constants (public static final).
 *   - Class can implement many interfaces; interface can extend many interfaces.
 *   - Interface reference can hold any implementing object -> polymorphism.
 *   - Cannot create object of an interface.
 *
 *  PRACTICE:
 *   1. Add a 'Bike' class implementing Car. What must you implement?
 *   2. Add default method 'fuelType()' to Car without touching FuelCar.
 *      Why is this useful when 100 classes already implement Car?
 *   3. Create interfaces Flyable and Swimmable, and a Duck implementing both.
 *   4. Try to change MAX_SPEED inside main. Read the error.
 *   5. Remove 'public' from FuelCar.start(). Read the error and explain it.
 * ============================================================
 */