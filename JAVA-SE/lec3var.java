public class lec3var {
    public static void main(String[] args) {
        //Integer data types
        byte b = 5;
        short s = 10;
        int i = 2000;     
        long l = 3000000000L; // long literals should have an 'L' at the end
        System.out.println("Integer values -->" +b +" , " + s + " , " + i + " , "+ l);
    }
}
/*
=====================================================================
                JAVA - VARIABLES & DATA TYPES (RECAP)
=====================================================================

1. STATICALLY TYPED LANGUAGE
---------------------------------------------------------------------
- Java is statically typed: the type of a variable is known at
  compile time.
- Syntax:   data type  identifier  =  value;
- Example:  int a = 10;
            int   -> data type
            a     -> identifier (variable name)
            10    -> value


2. VARIABLE
---------------------------------------------------------------------
- A name given to a memory location that stores a value.
- The value can change while the program runs.
- Must be declared with a data type before use.


3. TYPES OF DATA TYPES
---------------------------------------------------------------------
A) Primitive      : byte, short, int, long, float, double, char, boolean
B) Non-primitive  : String, Arrays, Classes, Interfaces, etc.


4. INTEGER TYPES  (whole numbers): byte, short, int, long
---------------------------------------------------------------------
  Type    Size              Range
  ------  ----------------  ------------------------------------------
  byte    1 byte  (8 bit)   -128 to 127                      (-2^7  to 2^7 - 1)
  short   2 bytes (16 bit)  -32,768 to 32,767                (-2^15 to 2^15 - 1)
  int     4 bytes (32 bit)  -2,147,483,648 to 2,147,483,647  (-2^31 to 2^31 - 1)
  long    8 bytes (64 bit)  -9,223,372,036,854,775,808 to
                             9,223,372,036,854,775,807       (-2^63 to 2^63 - 1)

- Integer types are signed: they can be positive or negative.
  (Exception: char is unsigned.)
- int is the default type for whole numbers.
- long literals must end with L:  long l = 3000000000L;


5. REAL NUMBERS (decimal numbers): float, double
---------------------------------------------------------------------
- Floating point number = a number that has a decimal point.
  It can be positive or negative.

  float
  - 32-bit, single precision (IEEE 754)
  - Precision: about 6-7 significant decimal digits
  - Range: approx +-3.40282347E+38
  - Literals end with f:  float f = 3.14f;
  - Use when memory is a concern (e.g. large arrays of decimals).

  double
  - 64-bit, double precision (IEEE 754)
  - Precision: about 15-16 significant decimal digits
  - Range: approx +-1.79769313486231570E+308
  - Default choice for decimal values:  double d = 3.14;
  - Used for long decimal numbers.
  - Math functions like sin, cos, avg work with double.

  DIFFERENCE: float vs double
  - double is more precise and stores larger numbers,
    but takes more memory (8 bytes vs 4 bytes).
  - double is used more often than float.


6. CHAR (single character)
---------------------------------------------------------------------
- Stores ONE character, written in single quotes:  char c = 'A';
- 16-bit Unicode character (2 bytes), unsigned.
- Range: 0 to 65,535  (Unicode u0000 to uffff)
- Can store any character from any language, digits and symbols.
- Often used together with String (a sequence of characters).
- char -> single quotes ' '      String -> double quotes " "

  Unicode:
  - Character encoding standard that represents text of different
    languages and scripts.
  - Every character gets a unique code point.
  - Java char uses 16 bits for one Unicode character.


7. BOOLEAN
---------------------------------------------------------------------
- Stores only two values: true or false.
- Represents 1 bit of information (exact memory size depends on
  the JVM).
- Used in conditions (if) and loops to control program flow.


8. LITERALS
---------------------------------------------------------------------
- Literals are fixed values assigned to variables.

  Literal type     Example
  ---------------  ---------------
  Integer          10
  Long             3000000000L
  Floating-point   3.14   /  3.14f
  Character        'A'
  String           "Hello"
  Boolean          true / false


9. QUICK SUMMARY TABLE
---------------------------------------------------------------------
  Type      Size     Example
  --------  -------  ----------------------
  byte      1 byte   byte b = 5;
  short     2 bytes  short s = 10;
  int       4 bytes  int i = 20;
  long      8 bytes  long l = 3000000000L;
  float     4 bytes  float f = 3.14f;
  double    8 bytes  double d = 3.14;
  char      2 bytes  char c = 'A';
  boolean   1 bit*   boolean flag = true;
  (* JVM dependent)
the single precision means in float is that it uses 32 bits to represent a floating-point number, which allows for a range of approximately ±3.40282347E+38F (6-7 significant decimal digits). The double precision means in double is that it uses 64 bits to represent a floating-point number, which allows for a range of approximately ±1.79769313486231570E+308 (15 significant decimal digits).
the double precision means in double is that it uses 64 bits to represent a floating-point number, which allows for a range of approximately ±1.79769313486231570E+308 (15-16 significant decimal digits).
keywords are the reserved words in Java that have a predefined meaning and cannot be used as identifiers (variable names, method names, class names, etc.). Examples of keywords include: int, float, if, else, while, for, class, public, static, void, return, etc. There are 50 keywords in Java.
=====================================================================
*/

