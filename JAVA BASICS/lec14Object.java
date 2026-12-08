/*
 * ============================================================
 *  LECTURE 14 : OBJECTS DEEP DIVE
 *  File name must be: lec14Object.java
 *  Run: javac lec14Object.java  ->  java lec14Object
 * ============================================================
 *
 *  TOPICS:
 *   1. What does an object contain internally? (Stack vs Heap)
 *   2. Object size in Java
 *   3. Call by value vs Call by reference
 *   4. Is Java call by value or reference? (Practical proofs)
 *   5. Shallow copy vs Deep copy
 */

import java.util.Arrays;

public class lec14Object {

    // ========================================================
    // Helper classes used in the demos
    // ========================================================
    static class Student {
        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Student{id=" + id + ", name=" + name + "}";
        }
    }

    static class Address {
        String city;

        Address(String city) {
            this.city = city;
        }
    }

    static class Person {
        String name;        // String is immutable -> safe to share
        Address address;    // an OBJECT inside an object (reference)
        int[] scores;       // an ARRAY inside an object (reference)

        Person(String name, Address address, int[] scores) {
            this.name = name;
            this.address = address;
            this.scores = scores;
        }

        // ---- Shallow copy: copies the references only ----
        Person shallowCopy() {
            return new Person(this.name, this.address, this.scores);
        }

        // ---- Deep copy: creates NEW inner objects too ----
        Person deepCopy() {
            return new Person(
                    this.name,                          // immutable, sharing is fine
                    new Address(this.address.city),     // brand new Address object
                    this.scores.clone()                 // brand new array (ok for int[])
            );
        }

        @Override
        public String toString() {
            return name + " | city=" + address.city + " | scores=" + Arrays.toString(scores);
        }
    }

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        // ----------------------------------------------------
        // Your original code (primitives live directly in stack)
        // ----------------------------------------------------
        int x = 4;
        int y = 5;
        int c = x + y;
        System.out.println("c = " + c);

        // ====================================================
        // 1. WHAT DOES AN OBJECT CONTAIN INTERNALLY?
        // ====================================================
        // JVM memory has two main parts:
        //
        //   STACK : local variables, method calls. Small, fast.
        //   HEAP  : all objects live here. Big, managed by Garbage Collector.
        //
        //   Student s = new Student(1, "Rahul");
        //
        //      STACK                      HEAP
        //   +---------+             +-----------------------+
        //   | s (ref) | ----------> | Object Header         |
        //   +---------+             | id   = 1              |
        //                           | name = (ref) ---------+--> "Rahul" (String object)
        //                           +-----------------------+
        //
        //   - 's' is NOT the object. It is a REFERENCE (like an address / remote control).
        //   - 'new' creates the object on the heap.
        //   - Primitive fields (int, double...) are stored INSIDE the object.
        //   - Object fields (String, Address...) store only a REFERENCE inside the object.
        //
        //   An object has:
        //     a) Object header : metadata (class info, hashcode, lock info, GC info)
        //     b) Instance fields : the actual data
        //     c) Padding : extra bytes so total size is a multiple of 8
        //
        Student s1 = new Student(1, "Rahul");
        Student s2 = s1;      // copies the REFERENCE, NOT the object. Only ONE object exists.
        s2.name = "Aman";
        System.out.println("s1 = " + s1);     // also shows Aman!
        System.out.println("s1 == s2 ? " + (s1 == s2));   // true -> same object
        // '==' on objects compares ADDRESSES (references), not the content.

        // ====================================================
        // 2. OBJECT SIZE IN JAVA
        // ====================================================
        // Java has NO sizeof() like C/C++. Size depends on JVM, but for a
        // typical 64-bit HotSpot JVM (with compressed pointers, the default):
        //
        //   Primitive sizes:
        //     byte=1  short=2  char=2  int=4  float=4  long=8  double=8  boolean~1 byte
        //
        //   Object header   = 12 bytes
        //   Reference field = 4 bytes (compressed)
        //   Total is rounded UP to a multiple of 8 (padding)
        //
        //   Example:  class A { int a; int b; }
        //       12 (header) + 4 + 4 = 20  -> padded to 24 bytes
        //
        //   Example:  class Student { int id; String name; }
        //       12 + 4 (id) + 4 (name ref) = 20 -> padded to 24 bytes
        //       (The "Rahul" String object is SEPARATE and has its own size.)
        //
        //   Empty object (class B {})  = 12 -> padded to 16 bytes.
        //
        //   Important: size of an object counts only its own fields.
        //   Objects it points to are NOT included ("shallow size").
        //   To measure exactly, use the JOL library (org.openjdk.jol) or
        //   java.lang.instrument.Instrumentation.getObjectSize().
        //
        //   Arrays:  header(16: 12 + 4 length) + elements.   int[10] = 16 + 40 = 56 bytes.

        // ====================================================
        // 3. CALL BY VALUE vs CALL BY REFERENCE
        // ====================================================
        // CALL BY VALUE     : function gets a COPY of the variable's value.
        //                     Changing the copy does NOT change the original.
        // CALL BY REFERENCE : function gets the variable ITSELF (an alias).
        //                     Changing it inside DOES change the original variable,
        //                     even re-pointing it to something else (C++: void f(int &a)).
        //
        // C++ supports both (pass by value, pass by pointer, pass by &reference).
        // C   passes by value only (simulates reference using pointers).
        // JAVA: ALWAYS CALL BY VALUE. There is NO call by reference in Java.
        //
        // The confusion: for objects, the VALUE that is copied is the REFERENCE
        // (address). So you get a copy of the address, not the object and not the
        // original variable.

        // ====================================================
        // 4. PRACTICAL PROOFS THAT JAVA IS CALL BY VALUE
        // ====================================================

        System.out.println("\n--- Proof 1: primitive ---");
        int num = 10;
        changePrimitive(num);
        System.out.println("num after call = " + num);          // 10 (unchanged)

        System.out.println("\n--- Proof 2: modify object through the reference ---");
        Student st = new Student(1, "Rahul");
        modifyObject(st);
        System.out.println("st after modifyObject = " + st);    // CHANGED: name = Changed
        // Why? Copy of the address points to the SAME object, so changing
        // the object's field is visible to everyone holding that address.

        System.out.println("\n--- Proof 3: reassign the reference (the key proof!) ---");
        Student st2 = new Student(2, "Neha");
        reassignObject(st2);
        System.out.println("st2 after reassignObject = " + st2); // UNCHANGED: still Neha
        // Inside the function: s = new Student(...) only changes the LOCAL copy
        // of the address. The caller's variable still points to the old object.
        // If Java were call by reference, st2 would now point to the new object.
        //
        //   Before:  st2 ---> [Neha]            s (copy) ---> [Neha]
        //   After :  st2 ---> [Neha]            s (copy) ---> [New Student]

        System.out.println("\n--- Proof 4: swap does not work ---");
        int a = 1, b = 2;
        swapInts(a, b);
        System.out.println("a=" + a + ", b=" + b);              // a=1, b=2

        Student p = new Student(1, "P");
        Student q = new Student(2, "Q");
        swapStudents(p, q);
        System.out.println("p=" + p + ", q=" + q);              // still P and Q
        // In C++ swap(int &a, int &b) works. In Java it is impossible with
        // plain variables, because only copies are passed.
        // To really swap, change the object CONTENTS (fields), or return values.

        System.out.println("\n--- Proof 5: String is immutable ---");
        String str = "Hello";
        changeString(str);
        System.out.println("str after call = " + str);          // Hello
        // s = s + " World" creates a NEW String; the old one can never change.

        System.out.println("\n--- Proof 6: arrays are objects ---");
        int[] arr = {1, 2, 3};
        modifyArray(arr);
        System.out.println("arr after modifyArray = " + Arrays.toString(arr)); // [99, 2, 3]
        reassignArray(arr);
        System.out.println("arr after reassignArray = " + Arrays.toString(arr)); // still [99, 2, 3]

        // ====================================================
        // 5. SHALLOW COPY vs DEEP COPY
        // ====================================================
        // 0) Plain assignment  (Person p2 = p1)  -> NOT a copy at all.
        //    Both variables point to the SAME object.
        //
        // 1) SHALLOW COPY -> a NEW outer object is created, but its inner
        //    objects/arrays are SHARED (only the references are copied).
        //
        // 2) DEEP COPY    -> a NEW outer object AND new copies of all inner
        //    objects/arrays. Completely independent from the original.
        //
        //   Original:  p1 --> [Person] --address--> [Address "Bhopal"]
        //
        //   Shallow :  p1 --> [Person] --address--+
        //                                         +--> [Address "Bhopal"]   (shared!)
        //              p2 --> [Person'] --address-+
        //
        //   Deep    :  p1 --> [Person]  --address--> [Address "Bhopal"]
        //              p2 --> [Person'] --address--> [Address' "Bhopal"]   (separate)
        //
        System.out.println("\n--- Plain assignment ---");
        Person original = new Person("Rahul", new Address("Bhopal"), new int[]{10, 20, 30});
        Person same = original;
        same.name = "Changed";
        System.out.println("original: " + original);   // name changed, it's the same object
        original.name = "Rahul";                         // restore

        System.out.println("\n--- Shallow copy ---");
        Person shallow = original.shallowCopy();
        shallow.name = "ShallowRahul";        // String reassigned -> only copy changes
        shallow.address.city = "Delhi";       // shared Address object modified -> original also changes!
        shallow.scores[0] = 999;              // shared array modified -> original also changes!
        System.out.println("original: " + original);
        System.out.println("shallow : " + shallow);

        // reset original for the deep copy demo
        original = new Person("Rahul", new Address("Bhopal"), new int[]{10, 20, 30});

        System.out.println("\n--- Deep copy ---");
        Person deep = original.deepCopy();
        deep.name = "DeepRahul";
        deep.address.city = "Mumbai";         // only the copy's Address changes
        deep.scores[0] = 777;                 // only the copy's array changes
        System.out.println("original: " + original);   // untouched
        System.out.println("deep    : " + deep);

        System.out.println("\nSame Address object? shallow: "
                + (original.address == original.shallowCopy().address)
                + " | deep: " + (original.address == original.deepCopy().address));

        // Ways to make copies in Java:
        //   - Copy constructor (as above, most recommended)
        //   - clone() method (Cloneable) -> shallow by default
        //   - Arrays.copyOf(), array.clone() -> shallow for object arrays,
        //     but fine for primitive arrays (like int[])
        //   - Serialization / libraries (e.g. Jackson, Gson) for complex deep copies
        //
        // Note on arrays of objects:
        //   Student[] a = {...};  Student[] b = a.clone();  -> SHALLOW:
        //   new array, but same Student objects inside.
    }

    // ========================================================
    // Functions used in the proofs
    // ========================================================

    static void changePrimitive(int n) {
        n = 100;                       // changes only the local copy
    }

    static void modifyObject(Student s) {
        s.name = "Changed";            // follows the address -> changes the REAL object
    }

    static void reassignObject(Student s) {
        s = new Student(99, "New");    // only the local copy of the address changes
    }

    static void swapInts(int a, int b) {
        int temp = a;
        a = b;
        b = temp;                      // swaps only local copies
    }

    static void swapStudents(Student a, Student b) {
        Student temp = a;
        a = b;
        b = temp;                      // swaps only local copies of the addresses
    }

    static void changeString(String s) {
        s = s + " World";              // new String object, local variable only
    }

    static void modifyArray(int[] arr) {
        arr[0] = 99;                   // real array modified
    }

    static void reassignArray(int[] arr) {
        arr = new int[]{7, 7, 7};      // local copy of the address re-pointed
    }
}

/*
 * ============================================================
 *  QUICK SUMMARY
 * ============================================================
 *  Object        : lives on HEAP; variable on stack holds only a REFERENCE.
 *  Object size   : header (12) + fields, rounded up to multiple of 8 (typical 64-bit JVM).
 *  Java          : ALWAYS call by value. For objects, the copied value is the address.
 *  Modify object : visible outside (same object).
 *  Reassign ref  : NOT visible outside (only local copy of the address changes).
 *  ==  on objects: compares addresses; use .equals() to compare content.
 *  Shallow copy  : new outer object, SHARED inner objects.
 *  Deep copy     : new outer object + new inner objects (fully independent).
 *
 *  INTERVIEW LINE:
 *  "Java is strictly pass-by-value. When we pass an object, we pass a copy
 *   of its reference, so we can modify the object but cannot change which
 *   object the caller's variable points to."
 *
 *  PRACTICE:
 *   1. Write a function that changes a Student's id. Is the change visible in main? Why?
 *   2. Try to write a swap(int, int) that works in Java. (Hint: use an array or return values.)
 *   3. Add a 'List<String> hobbies' field to Person and write a correct deep copy.
 *   4. Predict the output before running: Student[] b = a.clone(); b[0].name = "X";
 * ============================================================
 */