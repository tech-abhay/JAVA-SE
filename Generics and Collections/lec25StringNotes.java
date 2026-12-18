// ================= JAVA STRINGS =================
// File ka naam : StringNotes.java
// String --> characters ka sequence, ye ek class hai (primitive nahi)

public class lec25StringNotes {
    public static void main(String[] args) {
        Demo.main(args);
        Demo2.main(args);
        Demo3.main(args);
        Demo4.main(args);
    }
}

// ---------- 1. Literal vs new ----------
// ==       --> reference (address) compare karta hai
// equals() --> value compare karta hai

class Demo {
    public static void main(String[] args) {
        String s1 = "Hello"; // Literal --> String pool
        String s2 = "Hello"; // pool wala same object

        System.out.println(s1 == s2); // true

        String s3 = new String("Aditya");  // using new operator --> naya heap object
        String s4 = new String("Aditya");

        System.out.println(s3 == s4);      // false
        System.out.println(s3.equals(s4)); // true
    }
}

// ---------- 2. String Pool ----------
// Pool heap ke andar ek special area hai (Java 7 se)
// Same literal dobara aaye to naya object nahi banta --> memory bachti hai

class Demo2 {
    public static void main(String[] args) {
        String s1 = "Ja" + "va"; // compile time par hi "Java" ban jata hai
        String s2 = "Java";

        System.out.println(s1 == s2); // true

        String s3 = "Hello";
        String s4 = s3 + " World";    // variable hai, isliye runtime par naya heap object
        String s5 = "Hello World";

        System.out.println(s4 == s5);          // false
        System.out.println(s4.intern() == s5); // true, intern() pool wala reference deta hai

        String s6 = "Hello";
        String s7 = s6;               // same reference copy

        System.out.println(s6 == s7); // true

        String s8 = "Hello";
        s8 = "World";                 // "Hello" change nahi hua, s8 ab naye object ko point karta hai

        System.out.println(s8);       // World

        String s9 = new String("Hello");
        String s10 = "Hello";

        System.out.println(s9 == s10); // false
    }
}

// String pool --> "Hello", " World", "Hello World"
// Heap --> s4 wala "Hello World", s9 wala "Hello"

// ---------- 3. Problem of Immutability ----------
// "0" --> "01" --> "012" --> "0123" --> "01234"
// Har baar naya object banta hai, purana garbage ban jata hai (loop me slow)

class Demo3 {
    public static void main(String[] args) {
        String s = "";

        for(int i=0; i<5; i++) {
            s += i; // s = s + i;
            System.out.println(s);
        }
    }
}

// ---------- 4. Solution : StringBuilder ----------
// StringBuilder mutable hai --> usi object me add karta hai
// StringBuffer bhi mutable hai, par synchronized (thread safe, thoda slow)

class Demo4 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<5; i++) {
            sb.append(i);
        }

        System.out.println(sb.toString()); // 01234
    }
}

/*
---------- 5. String immutable kyu hai ? ----------
1. String Pool : ek object bahut variables share karte hain, ek change kare to sab badal jata
2. Security : file path, URL, username beech me badal nahi sakte
3. Thread safety : change hi nahi hota, to share karna safe
4. HashMap key : hashCode ek baar calculate hokar cache ho jata hai

---------- 6. Internal working ----------
- String class final hai (extend nahi kar sakte)
- Andar private final byte[] value hota hai (Java 8 tak char[])
- concat(), replace(), toUpperCase() kuch change hone par naya String dete hain
*/