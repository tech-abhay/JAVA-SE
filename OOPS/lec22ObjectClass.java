/*
 * ============================================================
 *  LECTURE 22 : THE Object CLASS
 *  File name must be: lec22ObjectClass.java
 *  (Rename file and class if your lecture number is different.)
 *  Run: javac lec22ObjectClass.java  ->  java lec22ObjectClass
 * ============================================================
 *
 *  TOPICS (to the point):
 *   1. What is the Object class, why every class extends it
 *   2. toString()
 *   3. equals() vs ==
 *   4. hashCode() and the equals-hashCode contract (HashSet / HashMap)
 *   5. getClass() and instanceof
 *   6. clone(): shallow vs deep copy
 *   7. wait(), notify(), notifyAll()
 *   8. finalize() and other notes
 *   9. Best practices
 *  10. Interview Q&A
 */

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class lec22ObjectClass {

    // ========================================================
    // 1. WHAT IS THE Object CLASS?
    // ========================================================
    // java.lang.Object is the ROOT (top parent) of every class in Java.
    // If you don't write 'extends', Java adds 'extends Object' for you.
    //   class Student { }   ==   class Student extends Object { }
    //
    // WHY? So every object in Java gets a common set of basic behaviours,
    // and a variable of type Object can hold ANYTHING (polymorphism):
    //     Object o = "text";  o = 10;  o = new Student();
    // Collections, println(), HashMap etc. all depend on these methods.
    //
    // The methods every object gets (11 in total):
    //   toString()     equals(Object)     hashCode()      getClass()
    //   clone()        finalize()         wait() x3       notify()      notifyAll()
    // ========================================================

    // A class with NOTHING written inside it: it still has all Object methods.
    static class Plain { }

    // ========================================================
    // YOUR Student CLASS (cleaned up)
    // ========================================================
    // Changes made to your code:
    //  1) equals(): name compared with Objects.equals(), NOT with ==.
    //     '==' on Strings compares addresses. It only worked for you because both
    //     "Aditya" literals share the String pool. new String("Aditya") would fail.
    //  2) clone() is public and returns Student (no cast needed outside).
    //  3) Added a constructor.
    // ========================================================
    static class Student implements Cloneable {
        String name;
        int age;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // ---- 2. toString ----
        // Default is  ClassName@hexHashCode  (useless for debugging).
        // Override it to show the real data. println(obj) calls it automatically.
        @Override
        public String toString() {
            return name + " , " + age;
        }

        // ---- 3. equals ----
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;                          // same object
            if (obj == null) return false;                         // nothing is equal to null
            if (obj.getClass() != this.getClass()) return false;   // different type -> not equal
                                                                   // (without this: ClassCastException)
            Student s = (Student) obj;
            return this.age == s.age && Objects.equals(this.name, s.name);   // null-safe compare
        }

        // ---- 4. hashCode ----
        @Override
        public int hashCode() {
            // same fields as equals(), always
            return Objects.hash(name, age);
        }

        // ---- 6. clone ----
        @Override
        public Student clone() throws CloneNotSupportedException {
            return (Student) super.clone();
        }
    }

    // ---- A WRONG equals: compares Strings with == ----
    static class WrongEquals {
        String name;

        WrongEquals(String name) { this.name = name; }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof WrongEquals)) return false;
            return this.name == ((WrongEquals) obj).name;          // BUG: compares addresses
        }

        @Override
        public int hashCode() { return Objects.hashCode(name); }
    }

    // ---- equals WITHOUT hashCode: breaks HashSet / HashMap ----
    static class OnlyEquals {
        int id;

        OnlyEquals(int id) { this.id = id; }

        @Override
        public boolean equals(Object obj) {
            return obj instanceof OnlyEquals && ((OnlyEquals) obj).id == this.id;
        }
        // hashCode() NOT overridden -> uses default (based on memory address)
    }

    // ========================================================
    // 6. clone(): SHALLOW vs DEEP
    // ========================================================
    // clone() makes a copy of an object.
    //   - Object.clone() is protected: you must override it.
    //   - The class must implement Cloneable (a marker interface with no methods),
    //     otherwise clone() throws CloneNotSupportedException.
    //   - Default clone is SHALLOW: primitives and Strings are fine, but object
    //     fields are copied as REFERENCES (original and copy share the same inner object).
    //   - DEEP copy: also clone the inner objects yourself.
    // ========================================================
    static class Address {
        String city;

        Address(String city) { this.city = city; }
    }

    static class ShallowEmployee implements Cloneable {
        String name;
        Address address;

        ShallowEmployee(String name, Address address) {
            this.name = name;
            this.address = address;
        }

        @Override
        public ShallowEmployee clone() throws CloneNotSupportedException {
            return (ShallowEmployee) super.clone();               // address is shared
        }
    }

    static class DeepEmployee implements Cloneable {
        String name;
        Address address;

        DeepEmployee(String name, Address address) {
            this.name = name;
            this.address = address;
        }

        @Override
        public DeepEmployee clone() throws CloneNotSupportedException {
            DeepEmployee copy = (DeepEmployee) super.clone();
            copy.address = new Address(this.address.city);        // our own Address for the copy
            return copy;
        }
    }

    static class NotCloneable {
        Object tryClone() throws CloneNotSupportedException {
            return super.clone();                                 // no Cloneable -> exception
        }
    }

    // ========================================================
    // 5. instanceof and getClass() with inheritance (your Demo2)
    // ========================================================
    static class Animal { }
    static class Dog extends Animal { }

    // ========================================================
    // 7. wait() / notify() / notifyAll()
    // ========================================================
    // Used for thread communication: one thread WAITS until another says "go".
    //   wait()      : releases the lock and sleeps until notified.
    //   notify()    : wakes ONE waiting thread.
    //   notifyAll() : wakes ALL waiting threads.
    // Rules:
    //   - Must be called inside a synchronized block on the SAME object,
    //     otherwise IllegalMonitorStateException.
    //   - Always call wait() inside a while loop that re-checks the condition
    //     (a thread can wake up without a notify: "spurious wakeup").
    // (Full multithreading comes later in the course.)
    // ========================================================
    static final Object lock = new Object();
    static boolean ready = false;

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) throws Exception {

        System.out.println("===== 1. Every class has Object's methods =====");
        Plain plain = new Plain();
        System.out.println("plain.hashCode()  = " + plain.hashCode());
        System.out.println("plain.getClass()  = " + plain.getClass().getName());
        System.out.println("Plain extends     = " + Plain.class.getSuperclass().getName());
        Object any = "I can hold a String";        // Object reference holds anything
        any = 10;
        any = new Student("Aditya", 28);
        System.out.println("Object variable now holds: " + any);

        System.out.println("\n===== 2. toString() =====");
        // Default toString = getClass().getName() + "@" + Integer.toHexString(hashCode())
        String expectedDefault = plain.getClass().getName() + "@" + Integer.toHexString(plain.hashCode());
        System.out.println("Default toString is ClassName@hex ? " + plain.toString().equals(expectedDefault));
        Student s1 = new Student("Aditya", 28);
        System.out.println(s1);                    // println calls s1.toString()
        System.out.println("Student is: " + s1);   // + also calls toString()

        System.out.println("\n===== 3. equals() vs == =====");
        Student s2 = new Student("Aditya", 28);
        System.out.println("s1 == s2        : " + (s1 == s2));          // false: two different objects
        System.out.println("s1.equals(s2)   : " + s1.equals(s2));       // true : same data
        Student same = s1;
        System.out.println("s1 == same      : " + (s1 == same));        // true : same object
        // Default Object.equals() is just ==.  Override it to compare data.

        Student s3 = new Student(new String("Aditya"), 28);             // name is a NEW String object
        System.out.println("s1.equals(s3) with Objects.equals : " + s1.equals(s3));   // true
        WrongEquals w1 = new WrongEquals("Aditya");
        WrongEquals w2 = new WrongEquals(new String("Aditya"));
        System.out.println("WrongEquals (uses ==) gives     : " + w1.equals(w2));     // false (bug)
        System.out.println("equals(null)    : " + s1.equals(null));     // false, no crash
        System.out.println("equals(other type): " + s1.equals("text")); // false, no ClassCastException

        System.out.println("\n===== 4. hashCode() and the contract =====");
        // CONTRACT (from your notes):
        //   If a.equals(b) is true  ->  a.hashCode() MUST equal b.hashCode().
        //   The reverse is NOT required: same hashCode does not mean equal (collision).
        System.out.println("s1.equals(s2)              : " + s1.equals(s2));
        System.out.println("s1.hashCode()==s2.hashCode(): " + (s1.hashCode() == s2.hashCode()));
        System.out.println("\"Aa\".hashCode() = " + "Aa".hashCode() + ",  \"BB\".hashCode() = " + "BB".hashCode()
                + "  -> equal? " + "Aa".equals("BB"));

        // Why it matters: HashSet / HashMap / Hashtable use hashCode() to find the BUCKET,
        // then equals() to compare inside the bucket.
        Set<Student> goodSet = new HashSet<>();
        goodSet.add(new Student("Aditya", 28));
        goodSet.add(new Student("Aditya", 28));
        System.out.println("HashSet with equals+hashCode, size   : " + goodSet.size());   // 1

        Set<OnlyEquals> badSet = new HashSet<>();
        badSet.add(new OnlyEquals(1));
        badSet.add(new OnlyEquals(1));
        System.out.println("HashSet with equals only, size       : " + badSet.size()
                + "   (should be 1, duplicates got in)");                                  // normally 2
        System.out.println("badSet.contains(new OnlyEquals(1))   : " + badSet.contains(new OnlyEquals(1)));

        System.out.println("\n===== 5. getClass() and instanceof =====");
        Animal a = new Animal();
        Animal d = new Dog();                                                // your Demo2
        System.out.println(a.getClass().getName());
        System.out.println(d.getClass().getName());                          // Dog: the REAL object type
        System.out.println("a instanceof Dog    : " + (a instanceof Dog));   // false
        System.out.println("d instanceof Animal : " + (d instanceof Animal));// true
        System.out.println("d instanceof Dog    : " + (d instanceof Dog));   // true
        System.out.println("s1 instanceof Object: " + (s1 instanceof Object));// true: everything is an Object
        System.out.println("d.getClass() == Animal.class : " + (d.getClass() == Animal.class));  // false: exact match
        // instanceof : true for the class AND its parents (subclass objects count).
        // getClass() ==: true only for the EXACT class.
        // equals(): getClass() check = strict.  instanceof check = allows subclasses.

        System.out.println("\n===== 6. clone() =====");
        Student copy = s1.clone();
        System.out.println("copy = " + copy + ", same object as s1? " + (copy == s1)
                + ", equals? " + copy.equals(s1));

        ShallowEmployee e1 = new ShallowEmployee("Rahul", new Address("Delhi"));
        ShallowEmployee e2 = e1.clone();
        e2.address.city = "Mumbai";                                          // change through the COPY
        System.out.println("SHALLOW: original city = " + e1.address.city
                + " (changed too! shared Address: " + (e1.address == e2.address) + ")");

        DeepEmployee f1 = new DeepEmployee("Neha", new Address("Delhi"));
        DeepEmployee f2 = f1.clone();
        f2.address.city = "Mumbai";
        System.out.println("DEEP   : original city = " + f1.address.city
                + " (safe! shared Address: " + (f1.address == f2.address) + ")");

        try {
            new NotCloneable().tryClone();
        } catch (CloneNotSupportedException ex) {
            System.out.println("Without Cloneable -> CloneNotSupportedException");
        }
        // Many developers prefer a COPY CONSTRUCTOR over clone():
        //   Student copy2 = new Student(s1.name, s1.age);

        System.out.println("\n===== 7. wait() / notifyAll() =====");
        try {
            lock.notify();                                                   // not inside synchronized
        } catch (IllegalMonitorStateException ex) {
            System.out.println("notify() outside synchronized -> IllegalMonitorStateException");
        }

        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                System.out.println("  Waiter: waiting for the signal...");
                while (!ready) {                                             // loop guards spurious wakeups
                    try {
                        lock.wait();                                         // releases lock and sleeps
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("  Waiter: got the signal, ready = " + ready);
            }
        });
        waiter.start();
        Thread.sleep(300);                                                   // let the waiter start waiting
        synchronized (lock) {
            ready = true;
            System.out.println("  Main  : set ready = true, calling notifyAll()");
            lock.notifyAll();
        }
        waiter.join();

        System.out.println("\n===== 8. finalize() =====");
        System.out.println("finalize() is DEPRECATED (for removal). Never rely on it.");
        System.out.println("Use try-with-resources / close() to release resources.");
    }
}

/*
 * ============================================================
 *  8. NOTES ON OTHER METHODS
 * ============================================================
 *  finalize() : called by the Garbage Collector before removing an object.
 *               No guarantee when (or if) it runs, slow, and risky.
 *               Deprecated since Java 9, marked for removal. Don't use it.
 *  Objects (with s) : helper class: Objects.equals(a, b), Objects.hash(...),
 *               Objects.hashCode(x), Objects.requireNonNull(x), Objects.toString(x).
 *
 *  9. BEST PRACTICES
 *   - Override equals() and hashCode() TOGETHER, using the SAME fields.
 *   - Compare Strings (and all objects) in equals() with Objects.equals(), never ==.
 *   - Don't use fields that change (mutable) inside hashCode() if the object is
 *     a HashMap key / HashSet element (see the immutability lecture).
 *   - Always override toString() for classes you debug or log.
 *   - Prefer a copy constructor or factory method over clone().
 *   - Don't use finalize().
 *   - Call wait() inside a while loop, notify/notifyAll inside synchronized.
 *   - Records give you equals, hashCode and toString automatically.
 *
 *  equals() RULES (the contract)
 *    reflexive   : x.equals(x) is true
 *    symmetric   : x.equals(y) == y.equals(x)
 *    transitive  : x=y and y=z  ->  x=z
 *    consistent  : same answer every time if nothing changed
 *    null        : x.equals(null) is false
 *
 * ============================================================
 *  SUMMARY
 * ============================================================
 *  Object       : root of all classes; gives toString, equals, hashCode,
 *                 getClass, clone, wait/notify, finalize.
 *  ==           : compares addresses (objects) / values (primitives).
 *  equals()     : default is ==; override to compare data.
 *  hashCode()   : equal objects MUST have equal hash codes (not the reverse).
 *  toString()   : readable text of an object; used by println and string +.
 *  getClass()   : real runtime class; instanceof includes parents.
 *  clone()      : shallow by default; deep needs extra work; needs Cloneable.
 *  wait/notify  : thread communication, only inside synchronized.
 *
 * ============================================================
 *  INTERVIEW Q&A (SDE ROLE)
 * ============================================================
 *  Q1. What is the Object class and why does every class extend it?
 *  A1. It is the root of the class hierarchy. Java adds 'extends Object' automatically
 *      so every object has common methods, and Object references can hold any object.
 *
 *  Q2. == vs equals()?
 *  A2. == compares references (addresses) for objects, values for primitives.
 *      equals() compares logical content, if the class overrides it.
 *      Default equals() behaves like ==.
 *
 *  Q3. What is the equals-hashCode contract?
 *  A3. If two objects are equal by equals(), their hashCode() must be equal.
 *      Unequal objects may share a hashCode (collision).
 *
 *  Q4. What happens if you override equals() but not hashCode()?
 *  A4. Equal objects can have different hash codes, so HashMap/HashSet put them in
 *      different buckets: duplicates in a set, and map.get() can fail to find the key.
 *
 *  Q5. How does HashMap use hashCode and equals?
 *  A5. hashCode picks the bucket; equals decides which entry inside the bucket
 *      matches the key.
 *
 *  Q6. Why compare Strings with Objects.equals() in equals() and not ==?
 *  A6. == compares addresses; two Strings with the same text can be different objects.
 *      Objects.equals() compares the text and is also null-safe.
 *
 *  Q7. getClass() vs instanceof inside equals()?
 *  A7. getClass() requires the exact same class (strict, keeps symmetry with subclasses).
 *      instanceof also accepts subclasses, which can break symmetry. Use one style consistently.
 *
 *  Q8. What does the default toString() print?
 *  A8. ClassName@hexadecimalHashCode.
 *
 *  Q9. Shallow copy vs deep copy in clone()?
 *  A9. Shallow copies the fields as they are (inner objects are shared). Deep also copies
 *      the inner objects, so original and copy are fully independent.
 *
 *  Q10. Why is Cloneable called a marker interface?
 *  A10. It has no methods. Its presence only tells Object.clone() that cloning is allowed.
 *
 *  Q11. Why must wait/notify be inside synchronized?
 *  A11. The thread must own the object's lock. Otherwise IllegalMonitorStateException.
 *
 *  Q12. wait() vs sleep()?
 *  A12. wait() releases the lock and waits for notify (Object method).
 *       sleep() keeps the lock and just pauses for a time (Thread method).
 *
 *  Q13. notify() vs notifyAll()?
 *  A13. notify wakes one waiting thread (any); notifyAll wakes all waiting threads.
 *
 *  Q14. Why is finalize() discouraged?
 *  A14. Unpredictable timing, performance cost, may never run. Deprecated for removal.
 *       Use try-with-resources.
 *
 *  Q15. Is it safe to use a mutable object as a HashMap key?
 *  A15. Risky: changing fields used in hashCode() makes the entry unreachable.
 *
 *  PRACTICE:
 *   1. Write class Book(title, author, price) with toString, equals, hashCode.
 *      Put 3 books (two equal) in a HashSet. What is the size?
 *   2. Remove hashCode() from your Student and re-run the HashSet test.
 *   3. Make Student have an Address field. Write a deep clone().
 *   4. Rewrite the clone with a copy constructor. Which one is simpler?
 *   5. Predict: Object o = new Dog(); o instanceof Animal ? o.getClass().getSimpleName() ?
 * ============================================================
 */