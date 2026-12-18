// ================= LEC 24 : JAVA INTERFACES =================
// File ka naam : InterfaceNotes.java
// Interface --> ek contract : "KYA karna hai" batata hai, "KAISE" class decide karti hai

public class lec24InterfaceNotes {
    public static void main(String[] args) {
        Demo.main(args);
        Demo2.main(args);
        Demo3.main(args);
        Demo4.main(args);
        Demo5.main(args);
        Demo6.main(args);
        Demo7.main(args);
        Demo8.main(args);
    }
}

// ---------- 1. Interface kaunsi problem solve karta hai ----------

/*
Without interface :
DebitCard d = new DebitCard();   // code ek hi class se chipak gaya (tight coupling)

With interface :
Payment p = new DebitCard();     // kal CreditCard chahiye to sirf object badlo
*/

class Demo {
    public static void main(String[] args) {
        Payment p = new DebitCard();
        p.pay();
    }
}

// polymorphism

interface Payment {
    void pay();     // by default public abstract
}

class CreditCard implements Payment {
    @Override
    public void pay() {
        System.out.println("Paying via credit card");
    }
}

class DebitCard implements Payment {
    @Override
    public void pay() {
        System.out.println("Paying via debit card");
    }
}

// ---------- 2. Variables inside interface ----------

class Demo2 {
    public static void main(String[] args) {
        // MathConstant r1 = new Random();
        // r1.fun();

        System.out.println(MathConstant.PI_VALUE);
    }
}

interface MathConstant {
    double PI_VALUE = 3.14;     // by default public static final
    int VALUE = 10;             // value change nahi kar sakte

    //void fun();
}

class Random implements MathConstant {
    // @Override
    // public void fun() {
    //     System.out.println(PI_VALUE);
    // }
}

// ---------- 3. Multiple Inheritance ----------
// class ek hi class extend kar sakti hai, par bahut saare interface implement kar sakti hai

class Demo3 {
    public static void main(String[] args) {
        C c = new C();
        c.fun();
        c.fun2();
    }
}

interface A {
    void fun();
}

interface B {
    void fun2();
}

class C implements A, B {
    @Override
    public void fun() {
        System.out.println("fun from A");
    }

    @Override
    public void fun2() {
        System.out.println("fun2 from B");
    }
}

// ---------- 4. Default, static, private methods ----------

// Java 8 --> default methods, static methods
// Java 9 --> private methods

/*
Default method kyu aaya ?
Purane interface me naya method add karte to saari implementing classes toot jaati.
default method me body hoti hai, isliye purana code chalta rehta hai.
Example : List.sort(), Iterable.forEach()
*/

class Demo4 {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.drive();

        Vehicle.brake();    // static method --> interface ke naam se call
        // v.brake();       // error
    }
}

interface Vehicle {
    default void drive() {
        System.out.println("Vehicle is driving");
        accelerate();
    }

    static void brake() {
        System.out.println("Vehicle is applying brake");
    }

    private void accelerate() {     // sirf interface ke andar use hoga
        System.out.println("Vehicle is Accelerating");
    }
}

class Car implements Vehicle {
    // @Override
    // public void drive() {
    //     System.out.println("Car is driving");
    // }
}

// ---------- 5. Diamond problem ----------
// Do interface me same default method ho to class ko override karna hi padega

class Demo5 {
    public static void main(String[] args) {
        DiamondD d = new DiamondD();
        d.fun();    // D
    }
}

interface DiamondA {
    void fun();
}

interface DiamondB extends DiamondA {
    default void fun() {
        System.out.println("B");
    }
}

interface DiamondC extends DiamondA {
    default void fun() {
        System.out.println("C");
    }
}

class DiamondD implements DiamondB, DiamondC {
    @Override
    public void fun() {
        System.out.println("D");
        // DiamondB.super.fun();    // B wala chahiye to aise call karo
    }
}

// ---------- 6. Java resolution priority rule ----------
// 1. Class ka method sabse pehle (class wins)
// 2. Phir sabse specific (child) interface
// 3. Phir bhi confusion ho to khud override karo

class Demo6 {
    public static void main(String[] args) {
        RuleC c = new RuleC();
        c.fun();    // Inside C class
    }
}

interface RuleA {
    default void fun() {
        System.out.println("Inside A interface");
    }
}

class RuleB {
    public void fun() {
        System.out.println("Inside B class");
    }
}

class RuleC extends RuleB implements RuleA {
    @Override
    public void fun() {     // isko comment karoge to "Inside B class" aayega
        System.out.println("Inside C class");
    }
}

// ---------- 7. Functional interface and lambda ----------
// Functional interface --> sirf EK abstract method
// default aur static method kitne bhi ho sakte hain
// Lambda --> us ek method ko short me likhna
// Examples : Runnable, Comparator

@FunctionalInterface
interface Greeting {
    void sayHello(String name);
}

class Demo7 {
    public static void main(String[] args) {
        Greeting g = name -> System.out.println("Hello " + name);
        g.sayHello("Java");
    }
}

// ---------- 8. Marker interfaces ----------
// Koi method nahi hota, sirf class ko "mark" karta hai
// Cloneable    --> clone() allowed, warna CloneNotSupportedException
// Serializable --> object ko byte stream me convert kar sakte hain
// RandomAccess --> index se fast access (ArrayList hai, LinkedList nahi)

class Student implements Cloneable, java.io.Serializable {
}

class Demo8 {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println(s instanceof Cloneable);                                 // true
        System.out.println(new java.util.ArrayList<>() instanceof java.util.RandomAccess);     // true
        System.out.println(new java.util.LinkedList<>() instanceof java.util.RandomAccess);    // false
    }
}

/*
---------- 9. Abstract class vs Interface ----------

Point         | Abstract class              | Interface
------------- | --------------------------- | -------------------------------
Keyword       | extends                     | implements
Inheritance   | sirf ek                     | multiple
Variables     | koi bhi type                | sirf public static final
Constructor   | haan                        | nahi
Methods       | abstract + normal           | abstract, default, static, private
Use           | "IS-A" + common state/code  | "CAN-DO" capability / contract

---------- 10. Real-world use cases and design thinking ----------

- Payment : CreditCard, DebitCard, UPI
- Notification : Email, SMS, WhatsApp
- JDBC : Connection interface, har database ka apna implementation
- Collections : List --> ArrayList, LinkedList

Design rule : "Program to an interface, not to an implementation"
*/