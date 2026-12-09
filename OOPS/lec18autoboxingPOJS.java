/*
 * ============================================================
 *  LECTURE 18 (PART 2) : WRAPPER CLASSES, AUTOBOXING, INTEGER CACHE, POJO
 *  File name must be: lec18autoboxingPOJS.java
 *  Run: javac lec18autoboxingPOJS.java  ->  java lec18autoboxingPOJS
 * ============================================================
 *
 *  TOPICS (to the point):
 *   1. Why Java allows only ONE public class per file
 *   2. Wrapper classes: what and why
 *   3. Autoboxing and Unboxing
 *   4. When Java does boxing/unboxing automatically
 *   5. NullPointerException during unboxing
 *   6. == vs .equals()
 *   7. Integer cache (-128 to 127) and how Integer works inside
 *   8. Wrapper utility methods and arithmetic (your assignments)
 *   9. POJO classes
 *  10. Interview traps + Q&A
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class lec18autoboxingPOJS {

    // ========================================================
    // 1. WHY ONLY ONE PUBLIC CLASS PER FILE?
    // ========================================================
    // Rule: the file name MUST be the same as the public class name.
    //   public class lec18autoboxingPOJS  ->  file: lec18autoboxingPOJS.java
    //
    // If two public classes were allowed in one file, the file could have
    // only one name, so the compiler/JVM could not find the other class by file name.
    //
    // Allowed: many NON-public classes in one file (but the best practice is
    // one class per file, or nested classes like we do here).
    // ========================================================

    // ========================================================
    // 2. WRAPPER CLASSES
    // ========================================================
    // Each primitive has a class (object) version:
    //   byte -> Byte       short -> Short      int -> Integer     long -> Long
    //   float -> Float     double -> Double    char -> Character  boolean -> Boolean
    //
    // WHY DO THEY EXIST?
    //   1. Collections need objects:  List<int> is NOT allowed, List<Integer> is.
    //   2. They can be null (primitives cannot).
    //   3. Useful methods: Integer.parseInt("12"), Integer.compare(a, b)...
    //   4. Generics work only with objects.
    //
    // int      : plain value, fast, default 0, never null.
    // Integer  : object, a bit slower, default null, can be null.
    // All wrappers are IMMUTABLE (value can't change once created).
    // ========================================================

    // ========================================================
    // 9. POJO = Plain Old Java Object
    // ========================================================
    // A simple class with:
    //   - private fields
    //   - public getters/setters
    //   - a no-argument constructor (and maybe one with arguments)
    //   - NO hard business logic, NO dependency on any framework
    //   - usually toString(), equals(), hashCode()
    // Frameworks (Spring, Hibernate, Jackson) create and fill POJOs for you:
    // a row from the database or a JSON from an API becomes a POJO object.
    // ========================================================
    static class Student {
        private int id;
        private String name;

        public Student() { }                     // no-arg constructor (frameworks need it)

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId()              { return id; }
        public void setId(int id)       { this.id = id; }
        public String getName()         { return name; }
        public void setName(String n)   { this.name = n; }

        @Override
        public String toString() {
            return "Student{id=" + id + ", name=" + name + "}";
        }
    }

    // Java 16+ shortcut for a POJO that only holds data:
    // getters (id(), name()), constructor, toString, equals, hashCode are automatic.
    record StudentRecord(int id, String name) { }

    // ---- helper methods for the overloading trap (section 10) ----
    static void show(long x)    { System.out.println("  show(long)"); }
    static void show(Integer x) { System.out.println("  show(Integer)"); }

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        // ====================================================
        // 3. AUTOBOXING AND UNBOXING
        // ====================================================
        // Autoboxing : primitive -> wrapper object   (Java does it automatically)
        // Unboxing   : wrapper object -> primitive   (Java does it automatically)
        //
        // Inside Java:
        //   Autoboxing  =  Integer.valueOf(x)
        //   Unboxing    =  y.intValue()
        System.out.println("===== 3. Autoboxing and Unboxing =====");
        int x = 10;
        Integer y = x;                           // AUTOBOXING: int -> Integer
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        Integer a = Integer.valueOf(20);         // (new Integer(20) is deprecated, don't use)
        int b = a;                               // UNBOXING: Integer -> int
        System.out.println("a = " + a + ", b = " + b);

        // ====================================================
        // 4. WHEN JAVA DOES IT AUTOMATICALLY
        // ====================================================
        //   1. Assignment:            Integer i = 5;       int j = i;
        //   2. Method arguments:      method(Integer) called with an int
        //   3. Collections:           list.add(5);  int v = list.get(0);
        //   4. Arithmetic:            Integer + Integer  (unboxed, added, result is int)
        //   5. Comparison with a primitive: Integer == int  (Integer is unboxed)
        System.out.println("\n===== 4. Where it happens automatically =====");
        List<Integer> list = new ArrayList<>();
        list.add(5);                             // autoboxing: int 5 -> Integer
        list.add(10);
        int first = list.get(0);                 // unboxing
        System.out.println("From list: " + first);

        Integer p = 10, q = 20;
        int sum = p + q;                         // both unboxed, added
        Integer boxedSum = p + q;                // result boxed again
        System.out.println("Sum = " + sum + ", boxed sum = " + boxedSum);

        Integer big = 200;
        int small = 200;
        System.out.println("Integer 200 == int 200 ? " + (big == small));   // true (unboxing)

        // ====================================================
        // 5. NullPointerException DURING UNBOXING
        // ====================================================
        // Wrapper can be null. Unboxing null calls null.intValue() -> NPE.
        System.out.println("\n===== 5. NullPointerException during unboxing =====");
        Integer n = null;
        try {
            int z = n;                           // same as n.intValue() -> crash
            System.out.println(z);
        } catch (NullPointerException e) {
            System.out.println("  NPE: cannot unbox a null Integer");
        }

        Map<String, Integer> marks = new HashMap<>();
        try {
            int m = marks.get("Rahul");          // get() returns null (key missing) -> NPE
            System.out.println(m);
        } catch (NullPointerException e) {
            System.out.println("  NPE: map.get() returned null and was unboxed");
        }
        // Safe way:
        int safe = marks.getOrDefault("Rahul", 0);
        System.out.println("  Safe value with getOrDefault = " + safe);

        // ====================================================
        // 6 and 7. == vs .equals() AND INTEGER CACHE
        // ====================================================
        // ==       on objects : compares ADDRESSES (are they the same object?)
        // .equals  on wrappers: compares VALUES
        //
        // INTEGER CACHE:
        //   Integer.valueOf(x) (used by autoboxing) keeps ready-made Integer
        //   objects for values -128 to 127. Same value in that range =
        //   SAME object. Outside the range, a NEW object is created each time.
        //
        //   Why? Small numbers are used a lot, so reusing saves memory and time.
        //   Caching = keeping ready copies to reuse instead of making new ones.
        System.out.println("\n===== 6 and 7. == vs equals, Integer cache =====");
        Integer s1 = 127, s2 = 127;
        System.out.println("127 == 127       : " + (s1 == s2));        // true  (cached, same object)

        Integer b1 = 128, b2 = 128;
        System.out.println("128 == 128       : " + (b1 == b2));        // false (two different objects)

        Integer c1 = 200, c2 = 200;                                    // your code
        System.out.println("200 == 200       : " + (c1 == c2));        // false
        System.out.println("intValue ==      : " + (c1.intValue() == c2.intValue()));   // true (1st way)
        System.out.println("equals           : " + c1.equals(c2));     // true (2nd way)

        int i1 = 200, i2 = 200;                                        // primitives
        System.out.println("int 200 == int 200: " + (i1 == i2));       // true (primitives compare values)

        // The cache is only for values created by valueOf / autoboxing.
        // Other wrappers with cache:  Byte, Short, Long (-128..127), Character (0..127), Boolean.
        // Float and Double have NO cache.
        Double d1 = 1.0, d2 = 1.0;
        System.out.println("Double 1.0 == 1.0: " + (d1 == d2));        // false

        // Safe rule: compare wrapper objects with .equals() (or compare(a, b)), never with ==.

        // ====================================================
        // 8. WRAPPER UTILITY METHODS (the "method class" assignment)
        // ====================================================
        System.out.println("\n===== 8. Utility methods =====");
        System.out.println("parseInt(\"123\")      = " + Integer.parseInt("123") + "   (String -> int)");
        System.out.println("valueOf(\"123\")       = " + Integer.valueOf("123") + "   (String -> Integer)");
        System.out.println("toString(55)         = " + Integer.toString(55) + "   (int -> String)");
        System.out.println("MAX_VALUE            = " + Integer.MAX_VALUE);
        System.out.println("MIN_VALUE            = " + Integer.MIN_VALUE);
        System.out.println("compare(5, 9)        = " + Integer.compare(5, 9) + "   (-1 means first is smaller)");
        System.out.println("max(5, 9)            = " + Integer.max(5, 9));
        System.out.println("toBinaryString(10)   = " + Integer.toBinaryString(10));
        System.out.println("Character.isDigit('7')= " + Character.isDigit('7'));
        System.out.println("Boolean.parseBoolean(\"true\") = " + Boolean.parseBoolean("true"));
        System.out.println("Double.parseDouble(\"2.5\") = " + Double.parseDouble("2.5"));

        // ====================================================
        // 9. POJO DEMO
        // ====================================================
        System.out.println("\n===== 9. POJO =====");
        Student st = new Student();
        st.setId(1);
        st.setName("Abhay");
        System.out.println(st);
        System.out.println("Name via getter: " + st.getName());

        StudentRecord rec = new StudentRecord(2, "Rahul");
        System.out.println(rec + " | name() = " + rec.name());

        // ====================================================
        // 10. INTERVIEW TRAPS (predict first, then check the output)
        // ====================================================
        System.out.println("\n===== 10. Interview traps =====");

        // Trap 1: list.remove(int index) vs list.remove(Object o)
        List<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 1));
        nums.remove(1);                          // int -> removes at INDEX 1 (the value 20)
        System.out.println("After remove(1)                 : " + nums);        // [10, 30, 1]
        nums.remove(Integer.valueOf(1));         // Object -> removes the VALUE 1
        System.out.println("After remove(Integer.valueOf(1)): " + nums);        // [10, 30]

        // Trap 2: equals between different wrapper types
        Long lg = 127L;
        System.out.println("Long.equals(127)  : " + lg.equals(127));     // false (127 is Integer)
        System.out.println("Long.equals(127L) : " + lg.equals(127L));    // true

        // Trap 3: overloading, widening beats boxing
        System.out.print("show(5) calls       :");
        show(5);                                 // show(long): widening int -> long wins over boxing

        // Trap 4: wrapper in a loop is slow
        //   Long total = 0L;  for (long k = 0; k < 1_000_000; k++) total += k;
        //   Each += unboxes and creates a NEW Long object. Use primitive long instead.
    }
}

/*
 * ============================================================
 *  SUMMARY
 * ============================================================
 *  Wrapper class   : object version of a primitive (int -> Integer).
 *  Autoboxing      : int -> Integer automatically  (Integer.valueOf).
 *  Unboxing        : Integer -> int automatically  (intValue). null causes NPE.
 *  ==              : compares addresses for objects.   .equals(): compares values.
 *  Integer cache   : -128 to 127 reused. 127 == 127 true, 128 == 128 false.
 *  Use             : .equals() for wrappers, primitives when null is not needed.
 *  POJO            : plain class with private fields, getters/setters,
 *                    no framework dependency. Used by Spring/Hibernate/Jackson.
 *  One public class per file: file name must match the public class name.
 *
 * ============================================================
 *  INTERVIEW Q&A (SDE ROLE)
 * ============================================================
 *  Q1. What are autoboxing and unboxing?
 *  A1. Automatic conversion between primitive and wrapper (int <-> Integer),
 *      done by the compiler using valueOf() and intValue().
 *
 *  Q2. Integer a = 127, b = 127; a == b ?   And with 128?
 *  A2. true for 127 (cached object), false for 128 (two different objects).
 *
 *  Q3. Why does the cache exist and what is its range?
 *  A3. Small numbers are used very often, so Java reuses objects to save memory
 *      and time. Range is -128 to 127 (upper limit can be changed with the JVM
 *      option -XX:AutoBoxCacheMax=<n>).
 *
 *  Q4. How do you compare two Integer objects correctly?
 *  A4. Use .equals(), or compare their intValue(), or Integer.compare(a, b).
 *
 *  Q5. When does unboxing throw NullPointerException?
 *  A5. When a wrapper is null and Java tries to convert it to a primitive
 *      (int z = nullInteger; or int v = map.get("missing");).
 *
 *  Q6. Why can't we write List<int>?
 *  A6. Generics work only with objects. Use List<Integer>; autoboxing converts values.
 *
 *  Q7. Difference between int and Integer?
 *  A7. int: primitive, default 0, cannot be null, faster. Integer: object, default
 *      null, can be null, usable in collections, has helper methods.
 *
 *  Q8. Are wrapper classes mutable?  Is String a wrapper?
 *  A8. Wrappers are immutable. String is not a wrapper (no primitive version).
 *
 *  Q9. list.remove(1) vs list.remove(Integer.valueOf(1)) on List<Integer>?
 *  A9. First removes the element at index 1, second removes the value 1.
 *
 *  Q10. Why is new Integer(5) discouraged?
 *  A10. It always creates a new object (bypasses the cache) and is deprecated.
 *       Use Integer.valueOf(5) or autoboxing.
 *
 *  Q11. Which wrapper classes have a cache?
 *  A11. Byte, Short, Integer, Long (-128..127), Character (0..127), Boolean.
 *       Float and Double have none.
 *
 *  Q12. Long l = 127L; l.equals(127) ?
 *  A12. false. equals() checks the type too: 127 is an Integer, not a Long.
 *
 *  Q13. show(long) vs show(Integer), call show(5). Which one runs?
 *  A13. show(long). Java prefers widening over boxing.
 *
 *  Q14. What is a POJO and why do frameworks like it?
 *  A14. A plain Java class (private fields, getters/setters, no special base class).
 *       Frameworks can create and fill it easily from DB rows or JSON.
 *
 *  Q15. Why does Java allow only one public class in a file?
 *  A15. File name must equal the public class name; two public classes would need
 *       two names for one file.
 *
 *  Q16. Performance problem with autoboxing?
 *  A16. In loops, boxing creates many temporary objects (Long total += k).
 *       Use primitives for heavy calculations.
 *
 *  PRACTICE:
 *   1. Predict, then run:  Integer a = 100, b = 100;  Integer c = 1000, d = 1000;
 *      print a == b and c == d.
 *   2. Write code that throws NPE through unboxing, then fix it with a null check.
 *   3. Create a POJO Employee (id, name, salary) with getters, setters, toString.
 *      Try the same with a record.
 *   4. Write a method that takes a String "1,2,3,4" and returns the sum
 *      using Integer.parseInt.
 *   5. Create List<Integer> [5, 10, 15, 20]. Remove the VALUE 10 (not index 10).
 * ============================================================
 */