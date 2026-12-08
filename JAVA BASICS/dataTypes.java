/*
 * JAVA DATA TYPES AND THEIR SIZES (notes + runnable code)
 * Save as DataTypes.java, then click Run above main in VS Code.
 *
 * PRIMITIVE TYPES (8 total)
 *   Type      Size       Range                              Default
 *   byte      1 byte     -128 to 127                        0
 *   short     2 bytes    -32,768 to 32,767                  0
 *   int       4 bytes    about -2.1 billion to 2.1 billion  0
 *   long      8 bytes    about -9.2e18 to 9.2e18            0L
 *   float     4 bytes    6-7 digits precision               0.0f
 *   double    8 bytes    15-16 digits precision             0.0
 *   char      2 bytes    0 to 65,535 (Unicode)              '\u0000'
 *   boolean   ~1 byte    true / false (size is JVM dependent) false
 *
 * NON-PRIMITIVE (reference) TYPES: String, arrays, classes, interfaces
 *   The variable holds only a reference (address), object lives on heap.
 *
 * KEY POINTS
 *  - Sizes are FIXED in Java (int is always 4 bytes on every machine).
 *  - Integer literal  -> int by default.      Use L for long:   10000000000L
 *  - Decimal literal  -> double by default.   Use f for float:  3.14f
 *  - char is 2 bytes because Java uses Unicode (UTF-16), not 1-byte ASCII.
 */
public class dataTypes {

    // Fields (class level) get DEFAULT values automatically.
    // Local variables (inside methods) do NOT, they must be assigned first.
    static byte b;
    static short s;
    static int i;
    static long l;
    static float f;
    static double d;
    static char c;
    static boolean flag;
    static String str;

    public static void main(String[] args) {
        sizesAndRanges();
        defaultValues();
        literals();
        overflow();
        wideningAndNarrowing();
        charAndInt();
        precision();
    }

    // 1) Size and range of each type
    static void sizesAndRanges() {
        System.out.println("=== 1) Sizes and ranges ===");
        System.out.println("byte   : " + Byte.BYTES + " byte,  " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short  : " + Short.BYTES + " bytes, " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int    : " + Integer.BYTES + " bytes, " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long   : " + Long.BYTES + " bytes, " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("float  : " + Float.BYTES + " bytes, max " + Float.MAX_VALUE);
        System.out.println("double : " + Double.BYTES + " bytes, max " + Double.MAX_VALUE);
        System.out.println("char   : " + Character.BYTES + " bytes, " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
        // boolean has no BYTES constant because its size is not fixed by the language
        System.out.println();
    }

    // 2) Default values of fields
    static void defaultValues() {
        System.out.println("=== 2) Default values (fields) ===");
        System.out.println("byte    : " + b);
        System.out.println("short   : " + s);
        System.out.println("int     : " + i);
        System.out.println("long    : " + l);
        System.out.println("float   : " + f);
        System.out.println("double  : " + d);
        System.out.println("char    : " + (int) c + " (that is '\\u0000')");
        System.out.println("boolean : " + flag);
        System.out.println("String  : " + str);   // null
        System.out.println();
    }

    // 3) Literals: L for long, f for float
    static void literals() {
        System.out.println("=== 3) Literals ===");
        int a = 100;
        long big = 10000000000L;      // without L -> error (number too large for int)
        float pi = 3.14f;             // without f -> error (3.14 is double)
        double e = 2.71828;
        char grade = 'A';
        boolean isJavaFun = true;

        System.out.println(a + " " + big + " " + pi + " " + e + " " + grade + " " + isJavaFun);

        // Other number systems
        int binary = 0b1010;          // 10
        int octal = 012;              // 10
        int hex = 0xA;                // 10
        int readable = 1_000_000;     // underscores allowed for readability
        System.out.println(binary + " " + octal + " " + hex + " " + readable);
        System.out.println();
    }

    // 4) Overflow: value goes past the range and wraps around
    static void overflow() {
        System.out.println("=== 4) Overflow ===");
        int max = Integer.MAX_VALUE;
        System.out.println("MAX_VALUE      : " + max);
        System.out.println("MAX_VALUE + 1  : " + (max + 1));     // wraps to MIN_VALUE

        byte x = 127;
        x++;                                                      // wraps to -128
        System.out.println("byte 127 + 1   : " + x);

        // Multiplying ints can overflow even when the result is stored in long
        int m = 100000;
        System.out.println("int * int      : " + (m * m));        // wrong (overflow)
        System.out.println("long * int     : " + ((long) m * m)); // correct
        System.out.println();
    }

    // 5) Type conversion
    // Widening (automatic, safe):  byte -> short -> int -> long -> float -> double
    // Narrowing (manual cast, may lose data): the other direction
    static void wideningAndNarrowing() {
        System.out.println("=== 5) Widening and narrowing ===");

        int i1 = 100;
        long l1 = i1;                 // widening, automatic
        double d1 = i1;               // widening, 100.0
        System.out.println(l1 + " " + d1);

        double pi = 3.99;
        int cut = (int) pi;           // narrowing, decimal part is cut (not rounded)
        System.out.println("(int) 3.99 = " + cut);

        int big = 130;
        byte wrapped = (byte) big;    // 130 does not fit in byte, wraps to -126
        System.out.println("(byte) 130 = " + wrapped);

        // Expression rule: byte, short, char are promoted to int in arithmetic
        byte p = 10, q = 20;
        int sum = p + q;              // result is int, not byte
        // byte wrong = p + q;        // error: int cannot go to byte without cast
        byte ok = (byte) (p + q);
        System.out.println(sum + " " + ok);

        // int / int gives int
        System.out.println("5 / 2   = " + (5 / 2));       // 2
        System.out.println("5 / 2.0 = " + (5 / 2.0));     // 2.5
        System.out.println();
    }

    // 6) char is really a number (Unicode value)
    static void charAndInt() {
        System.out.println("=== 6) char and int ===");
        char ch = 'A';
        System.out.println("'A' as number : " + (int) ch);        // 65
        System.out.println("'A' + 1       : " + (ch + 1));        // 66 (int)
        System.out.println("(char)('A'+1) : " + (char) (ch + 1)); // B
        System.out.println("(char) 97     : " + (char) 97);       // a
        System.out.println();
    }

    // 7) float vs double precision
    static void precision() {
        System.out.println("=== 7) Precision ===");
        float f1 = 1.1234567890123f;
        double d1 = 1.1234567890123;
        System.out.println("float  : " + f1);   // about 7 digits correct
        System.out.println("double : " + d1);   // about 15-16 digits correct

        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));   // 0.30000000000000004
        // Decimals cannot be stored exactly in binary.
        // For money use BigDecimal or store paise as long.
    }
}