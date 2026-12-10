/*
 * ============================================================
 *  LECTURE 21 : IMMUTABILITY (IMMUTABLE CLASSES)
 *  File name must be: lec21Immutability.java
 *  (Rename the file and the class if your lecture number is different.)
 *  Run: javac lec21Immutability.java  ->  java lec21Immutability
 * ============================================================
 *
 *  TOPICS (to the point):
 *   1. What is immutability
 *   2. How to build an immutable class (5 rules)  <- your Student/College code
 *   3. Why defensive copy is needed (broken version vs correct version)
 *   4. Immutable class with List and array fields
 *   5. String is immutable
 *   6. final variable vs immutable object
 *   7. Benefits: security, caching, multithreading
 *   8. HashMap key bug with a mutable key
 *   9. Records
 *  10. Interview Q&A
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class lec21Immutability {

    // ========================================================
    // 1. WHAT IS IMMUTABILITY?
    // ========================================================
    // Immutable object = once created, its data can NEVER change.
    // Mutable object   = data can be changed after creation (setters, public fields).
    //
    // Real life: a printed exam certificate is immutable. To "change" the
    // marks you must print a NEW certificate. A whiteboard is mutable.
    //
    // Java examples of immutable classes: String, Integer, Long, Double,
    // Boolean, LocalDate, BigDecimal, and objects from List.of().
    // ========================================================

    // ========================================================
    // 2. FIVE RULES TO MAKE A CLASS IMMUTABLE
    // ========================================================
    //  1) Make the class final            -> nobody can extend it and add changeable behaviour.
    //  2) Make all fields private final   -> no direct access, assigned only once.
    //  3) No setters                      -> nothing changes the fields.
    //  4) Constructor: DEEP COPY any mutable object that comes in (defensive copy).
    //  5) Getter: return a COPY of any mutable field (never the original reference).
    //
    //  Rules 4 and 5 are the ones people forget. Without them the object
    //  looks immutable but is not (see BadStudent below).
    // ========================================================

    // ---- A MUTABLE class (fields can be changed by anyone) ----
    static class College {
        String name;
        String address;

        College(String name, String address) {
            this.name = name;
            this.address = address;
        }
    }

    // ---- The CORRECT immutable class (your code) ----
    static final class Student {                         // rule 1
        private final int age;                           // rule 2
        private final String name;                       // String is already immutable, safe
        private final College college;                   // College is MUTABLE: needs rules 4 and 5

        Student(int age, String name, College college) {
            this.age = age;
            this.name = name;
            // rule 4: store our OWN copy. Outside code keeps its object, we keep ours.
            this.college = new College(college.name, college.address);
        }

        // rule 3: only getters, no setters
        public int getAge()    { return age; }
        public String getName() { return name; }

        public College getCollege() {
            // rule 5: hand out a COPY, so callers can't touch our inner object
            return new College(college.name, college.address);
        }

        // "Changing" an immutable object = create a NEW object with the new value
        public Student withAge(int newAge) {
            return new Student(newAge, name, college);
        }
    }

    // ========================================================
    // 3. THE BROKEN VERSION (looks immutable, but is NOT)
    // ========================================================
    // final fields and no setters, yet it leaks the College reference
    // in both the constructor and the getter.
    // ========================================================
    static final class BadStudent {
        private final int age;
        private final College college;

        BadStudent(int age, College college) {
            this.age = age;
            this.college = college;                      // stores caller's object (no copy)
        }

        public College getCollege() {
            return college;                              // gives the real object out (no copy)
        }
    }

    // ========================================================
    // 4. IMMUTABLE CLASS WITH List AND ARRAY FIELDS
    // ========================================================
    // List  : List.copyOf(list)  makes an independent, unmodifiable COPY.
    // Array : array.clone()      in constructor and getter.
    // TRAP  : Collections.unmodifiableList(list) is only a read-only VIEW of the
    //         original list. If someone changes the original, your "unmodifiable"
    //         list changes too.
    // ========================================================
    static final class Team {
        private final String name;
        private final List<String> members;
        private final int[] scores;

        Team(String name, List<String> members, int[] scores) {
            this.name = name;
            this.members = List.copyOf(members);         // independent copy, cannot be modified
            this.scores = scores.clone();                // copy of the array
        }

        public String getName()          { return name; }
        public List<String> getMembers() { return members; }      // already unmodifiable
        public int[] getScores()         { return scores.clone(); } // copy out
    }

    static final class ViewOnlyTeam {                    // the common mistake
        private final List<String> members;

        ViewOnlyTeam(List<String> members) {
            this.members = Collections.unmodifiableList(members);   // VIEW, not a copy
        }

        public List<String> getMembers() { return members; }
    }

    // ========================================================
    // 8. MUTABLE KEY BUG IN HashMap
    // ========================================================
    // HashMap puts a key into a bucket using its hashCode at the time of put().
    // If the key changes later, its hashCode changes, and the map can no
    // longer find it. Immutable keys (String, Integer) never have this problem.
    // ========================================================
    static class MutableKey {
        int id;

        MutableKey(int id) { this.id = id; }

        @Override
        public boolean equals(Object o) {
            return o instanceof MutableKey && ((MutableKey) o).id == this.id;
        }

        @Override
        public int hashCode() { return Integer.hashCode(id); }
    }

    // ========================================================
    // 9. RECORDS (Java 16+)
    // ========================================================
    // A record gives you: private final fields, constructor, getters,
    // equals, hashCode, toString. Fields can't be reassigned.
    // But a record is only SHALLOWLY immutable: a mutable component
    // (like a List) can still be changed unless you copy it yourself.
    // ========================================================
    record Point(int x, int y) { }

    record SafeTeam(String name, List<String> members) {
        SafeTeam {                                       // compact constructor
            members = List.copyOf(members);              // defensive copy
        }
    }

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== 2. Correct immutable class (your code) =====");
        College college = new College("IIT G", "Assam");
        Student s1 = new Student(28, "Aditya", college);

        System.out.println(s1.getCollege().name);        // IIT G
        s1.getCollege().name = "IIT B";                  // changes only a COPY
        System.out.println(s1.getCollege().name);        // IIT G  (unchanged)

        college.name = "IIT D";                           // change the ORIGINAL passed in the constructor
        System.out.println(s1.getCollege().name);        // IIT G  (still safe, we stored our own copy)

        Student s2 = s1.withAge(29);                     // new object, s1 untouched
        System.out.println("s1 age = " + s1.getAge() + ", s2 age = " + s2.getAge());

        System.out.println("\n===== 3. Broken 'immutable' class =====");
        College c2 = new College("NIT A", "Delhi");
        BadStudent bad = new BadStudent(20, c2);
        System.out.println("Before: " + bad.getCollege().name);   // NIT A
        c2.name = "HACKED";                              // outside change through constructor leak
        System.out.println("After changing original: " + bad.getCollege().name);   // HACKED
        bad.getCollege().name = "HACKED AGAIN";          // change through getter leak
        System.out.println("After changing via getter: " + bad.getCollege().name);

        System.out.println("\n===== 4. Lists and arrays =====");
        List<String> list = new ArrayList<>(List.of("Aman", "Neha"));
        int[] marks = {70, 80};
        Team team = new Team("Alpha", list, marks);
        list.add("Rahul");                               // change original list
        marks[0] = 0;                                    // change original array
        System.out.println("Team members : " + team.getMembers());           // [Aman, Neha]
        System.out.println("Team scores  : " + team.getScores()[0] + ", " + team.getScores()[1]);   // 70, 80
        try {
            team.getMembers().add("X");                  // not allowed
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify members: UnsupportedOperationException");
        }

        List<String> original = new ArrayList<>(List.of("A", "B"));
        ViewOnlyTeam view = new ViewOnlyTeam(original);
        original.add("C");                               // the 'unmodifiable' list changes!
        System.out.println("unmodifiableList is only a view: " + view.getMembers());   // [A, B, C]

        System.out.println("\n===== 5. String is immutable =====");
        String s = "java";
        s.toUpperCase();                                 // result thrown away, s unchanged
        s.concat(" rocks");                              // same
        System.out.println("s = " + s);                  // java
        s = s.toUpperCase();                             // s now points to a NEW String
        System.out.println("s = " + s);                  // JAVA
        String p1 = "hello", p2 = "hello";
        System.out.println("Same pooled object? " + (p1 == p2));   // true (String pool = caching)
        StringBuilder sb = new StringBuilder("java");    // StringBuilder is MUTABLE
        sb.append(" rocks");
        System.out.println("StringBuilder = " + sb);

        System.out.println("\n===== 6. final variable is NOT the same as immutable object =====");
        final StringBuilder fsb = new StringBuilder("hi");
        fsb.append(" there");                            // allowed: object content changes
        // fsb = new StringBuilder("x");                 // ERROR: reference can't change
        System.out.println(fsb);
        final List<Integer> fl = new ArrayList<>();
        fl.add(1);                                       // allowed
        System.out.println("final list still grows: " + fl);

        System.out.println("\n===== 8. Mutable key in HashMap =====");
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey(1);
        map.put(key, "value");
        System.out.println("Before change : " + map.get(key));              // value
        key.id = 2;                                      // key mutated AFTER put
        System.out.println("After change  : " + map.get(key));              // null
        System.out.println("With old key  : " + map.get(new MutableKey(1)));// null
        System.out.println("Map size      : " + map.size() + " (entry is stuck inside, unreachable)");
        Map<String, Integer> safe = new HashMap<>();
        safe.put("a", 1);
        System.out.println("String key is safe: " + safe.get("a"));

        System.out.println("\n===== 9. Records =====");
        Point pt = new Point(3, 4);
        System.out.println(pt + ", x = " + pt.x());
        // pt.x = 10;                                    // ERROR: fields are final
        List<String> names = new ArrayList<>(List.of("A"));
        SafeTeam st = new SafeTeam("T", names);
        names.add("B");
        System.out.println("SafeTeam members: " + st.members());   // [A]
    }
}

/*
 * ============================================================
 *  7. BENEFITS OF IMMUTABILITY
 * ============================================================
 *  1) SECURITY
 *     Data cannot be changed by mistake or by bad code after it is checked.
 *     Example: a file path, a username, a database URL or a network host name
 *     is validated once; if it were mutable, someone could change it AFTER
 *     validation and bypass the check.
 *
 *  2) CACHING
 *     Safe to reuse and share one object everywhere. Java does this for you:
 *     the String pool and the Integer cache (-128 to 127).
 *     String also caches its hashCode, so using Strings as HashMap keys is fast.
 *
 *  3) MULTITHREADING (thread safety)
 *     Problems in threads come from changing shared data at the same time.
 *     An immutable object never changes, so many threads can read it at once
 *     with NO locks and NO synchronized code.
 *
 *  4) Also: safe as HashMap/HashSet keys, simpler to reason about, no
 *     defensive copying needed by users, easy to test.
 *
 *  COST: every change creates a NEW object. For many small changes
 *  (like building a long text in a loop), use a mutable helper
 *  (StringBuilder), then create the final immutable object.
 *
 * ============================================================
 *  SUMMARY
 * ============================================================
 *  Immutable = state cannot change after creation.
 *  Recipe    : final class, private final fields, no setters,
 *              copy mutable inputs in the constructor, copy mutable outputs in getters.
 *  List      : List.copyOf (copy), not Collections.unmodifiableList (just a view).
 *  Array     : clone() in and out.
 *  final var : reference can't change; the object it points to can (not immutability).
 *  Benefits  : security, caching, thread safety.
 *  Record    : shallowly immutable; copy mutable components yourself.
 *
 * ============================================================
 *  INTERVIEW Q&A (SDE ROLE)
 * ============================================================
 *  Q1. What is an immutable class? How do you create one?
 *  A1. A class whose objects cannot change after creation. Make the class final,
 *      fields private final, no setters, deep copy mutable inputs in the constructor,
 *      return copies of mutable fields in getters.
 *
 *  Q2. Why is String immutable?
 *  A2. (1) String pool caching: many references share one object safely.
 *      (2) Security: file names, URLs, passwords, class names can't be changed after checks.
 *      (3) Thread safety. (4) hashCode can be cached, which makes HashMap keys fast.
 *
 *  Q3. Does 'final' make an object immutable?
 *  A3. No. final stops reassigning the reference. The object's content can still change
 *      (final StringBuilder, final List).
 *
 *  Q4. Why make the class itself final?
 *  A4. If it is not final, a child class can add setters or fields and break the guarantee.
 *
 *  Q5. What is a defensive copy and when is it needed?
 *  A5. Making your own copy of a mutable object. Needed in the constructor (incoming objects)
 *      and in getters (outgoing objects), so outside code can't modify your internals.
 *
 *  Q6. Collections.unmodifiableList vs List.copyOf?
 *  A6. unmodifiableList = read-only view of the SAME list (changes to the original show through).
 *      List.copyOf = independent immutable copy.
 *
 *  Q7. How are immutable objects thread-safe?
 *  A7. Their state never changes, so there are no race conditions and no locks needed.
 *
 *  Q8. Why is it risky to use a mutable object as a HashMap key?
 *  A8. If it changes after put(), its hashCode changes and the entry can't be found again.
 *
 *  Q9. How do you "change" an immutable object?
 *  A9. Create a new object with the new value (withAge(29), String.toUpperCase()).
 *
 *  Q10. Disadvantages of immutability?
 *  A10. More objects are created (memory/GC cost) for frequent changes.
 *
 *  Q11. Are records immutable?
 *  A11. Their fields are final, so they are shallowly immutable. A record holding a List
 *       is not deeply immutable unless you copy the list in the compact constructor.
 *
 *  Q12. Can you create an immutable class with a Date field?
 *  A12. Yes, but Date is mutable: copy it in the constructor and the getter
 *       (or better, use the immutable LocalDate).
 *
 *  PRACTICE:
 *   1. Make an immutable class Employee(id, name, Address) where Address is mutable.
 *      Prove with a test that changing the original Address does not change Employee.
 *   2. Remove the defensive copy from the getter and write a test that breaks it.
 *   3. Make Team store the list with Collections.unmodifiableList and show the leak.
 *   4. Create an immutable class Money(amount, currency) with an add() method
 *      that returns a NEW Money.
 *   5. Predict the output:  String s = "a"; s.concat("b"); System.out.println(s);
 * ============================================================
 */