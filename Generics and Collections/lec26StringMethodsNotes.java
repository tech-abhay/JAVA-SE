// ================= STRING METHODS, StringBuilder, StringBuffer =================
// File ka naam : StringMethodsNotes.java

public class lec26StringMethodsNotes {
    public static void main(String[] args) {
        Demo.main(args);
        Demo2.main(args);
        Demo3.main(args);
        Demo4.main(args);
    }
}

// ---------- 1. String banane ke tarike ----------

class Demo {
    public static void main(String[] args) {
        String s1 = new String();               // empty string ""
        String s2 = new String("Hello");

        String s3 = "Aditya";
        String s4 = new String(s3);

        // char array
        char[] arr = {'A', 'd', 'i', 't', 'y', 'a', ' ', 'T', 'a', 'n', 'd', 'o', 'n'};
        String s5 = new String(arr);            // copy banti hai
        arr[0] = 'B';                           // s5 par koi asar nahi
        System.out.println(s5);                 // Aditya Tandon

        // char array subset (start, count)
        String s6 = new String(arr, 0, 6);
        System.out.println(s6);                 // Bditya

        byte[] arr2 = {97, 98, 99};             // ASCII : a b c
        String s7 = new String(arr2, 0, 2);
        System.out.println(s7);                 // ab

        // StringBuilder / StringBuffer se String
        StringBuffer sb = new StringBuffer("Hello");
        String s8 = new String(sb);
        System.out.println(s8);                 // Hello
    }
}

// ---------- 2. Important String methods ----------

class Demo2 {
    public static void main(String[] args) {
        String s1 = new String("Aditya");
        String s2 = new String("abc");

        // Length / Emptiness
        System.out.println(s1.length());            // 6
        System.out.println(s1.isEmpty());           // false (length 0 ho to true)
        System.out.println(s1.isBlank());           // false (sirf spaces ho to true)

        // Character access
        System.out.println(s1.charAt(2));           // i
        char[] arr = s1.toCharArray();              // {'A', 'd', 'i', 't', 'y', 'a'}
        System.out.println(arr.length);             // 6

        // Comparison
        System.out.println(s1.equals(s2));             // false
        System.out.println(s1.equalsIgnoreCase(s2));   // false

        // Lexicographical comparison --> Dictionary
        System.out.println(s1.compareTo(s2));       // -32 ('A' - 'a')

        // Searching
        System.out.println(s1.contains("ity"));     // true
        System.out.println(s1.indexOf("ity"));      // 2
        System.out.println(s1.lastIndexOf("a"));    // 5
        System.out.println(s1.startsWith("Ad"));    // true

        // Extraction / transformation
        System.out.println(s1.substring(1));        // ditya
        System.out.println(s1.substring(1, 4));     // dit --> [ , )
        System.out.println(s1.toUpperCase());       // ADITYA
        System.out.println("  Hi  ".trim());        // Hi
        System.out.println("  Hi  ".strip());       // Hi (unicode friendly)
        System.out.println(s1.repeat(3));           // AdityaAdityaAditya
        System.out.println(s1.replace("ity", "abc"));     // Adabca
        System.out.println(s1.replaceAll("[ai]", "*"));   // Ad*ty* (regex leta hai)

        String s3 = "Aditya-Rohit-Rohan";
        String[] names = s3.split("-");
        for(String s : names) {
            System.out.println(s);
        }

        System.out.println(String.join("-", "a", "b", "c"));   // a-b-c

        // Conversion
        String s4 = String.valueOf(10);             // "10"
        System.out.println(s4);

        byte[] bytes = s1.getBytes();
        for(byte i : bytes) {
            System.out.print(i + " , ");
        }
        System.out.println();

        // intern()
        String s5 = new String("Hello");
        String s6 = s5.intern();                    // pool wala reference
        System.out.println(s5 == s6);               // false

        // format --> %s String, %d number
        String name = "Aditya";
        int age = 28;
        System.out.println("Hello " + name + ", your age is " + age);
        System.out.println(String.format("Hello %s, your age is %d", name, age));
    }
}

// ---------- 3. StringBuilder (mutable) ----------

class Demo3 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();     // default capacity 16

        sb.append("Aditya");
        sb.append("Tandon");
        sb.append("aaaaa");
        // 6 + 6 + 5 = 17

        System.out.println(sb.capacity());          // 34 --> (16 * 2) + 2
        sb.trimToSize();
        System.out.println(sb.capacity());          // 17
        sb.ensureCapacity(100);
        System.out.println(sb.capacity());          // 100

        StringBuilder s = new StringBuilder("Aditya");

        s.insert(2, 'o');
        System.out.println(s);                      // Adoitya
        s.delete(0, 2);                             // [ , )
        System.out.println(s);                      // oitya
        s.deleteCharAt(1);
        System.out.println(s);                      // otya
        s.replace(1, 3, "XY");
        System.out.println(s);                      // oXYa
        s.reverse();
        System.out.println(s);                      // aYXo
        System.out.println(s.charAt(1));            // Y
        s.setCharAt(3, 'r');
        System.out.println(s);                      // aYXr
    }
}

/*
---------- 4. Mutable vs Immutable ----------
Immutable : object change nahi hota, naya banta hai --> String
Mutable   : wahi object change hota hai --> StringBuilder, StringBuffer

---------- 5. StringBuilder vs StringBuffer ----------
Point        | StringBuilder          | StringBuffer
------------ | ---------------------- | -------------------------
Synchronized | nahi                   | haan
Thread safe  | nahi                   | haan (har method)
Speed        | fast                   | thoda slow
Use case     | single thread (normal) | shared object, multi thread
*/

// ---------- 6. Performance comparison ----------
// time machine ke hisab se alag aayega

class Demo4 {
    public static void main(String[] args) {
        int n = 20000;

        long start = System.nanoTime();
        String s = "";
        for(int i=0; i<n; i++) s += "a";            // har baar copy --> O(n^2)
        System.out.println("String        : " + (System.nanoTime() - start) / 1000 + " us");

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++) sb.append("a");      // O(n)
        System.out.println("StringBuilder : " + (System.nanoTime() - start) / 1000 + " us");

        start = System.nanoTime();
        StringBuffer sf = new StringBuffer();
        for(int i=0; i<n; i++) sf.append("a");      // O(n)
        System.out.println("StringBuffer  : " + (System.nanoTime() - start) / 1000 + " us");
    }
}

/*
---------- 7. Interview questions ----------

Q1. == aur equals() me difference ?
A.  == reference check karta hai, String ka equals() value check karta hai.

Q2. new String("abc") kitne object banata hai ?
A.  Do tak : ek pool me (agar pehle se nahi hai), ek heap me.

Q3. String immutable kyu hai ?
A.  String pool, security, thread safety, hashCode caching.

Q4. Password ke liye char[] kyu ?
A.  char[] ko kaam ke baad clear kar sakte hain, String ko nahi.

Q5. String key HashMap me achhi kyu hai ?
A.  Value change nahi hoti aur hashCode cache ho jata hai.

Q6. Kya StringBuilder equals() value compare karta hai ?
A.  Nahi, reference compare karta hai. toString().equals() use karo.
*/