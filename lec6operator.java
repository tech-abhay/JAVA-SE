<<<<<<< HEAD
public class lec6operator {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        // Example of short-circuiting with logical operators
        boolean result1 = (a < b) && (a++ > 0); // The second condition is not evaluated because the first condition is false
        System.out.println("Result of logical AND with short-circuiting: " + result1);

    }
}
/*
=====================================================================
                    JAVA OPERATORS (RECAP)
=====================================================================

1. ARITHMETIC OPERATORS  ( +  -  *  /  %  ++  -- )
---------------------------------------------------------------------
- +  add         -  subtract      *  multiply
- /  divide      (int / int gives int:  5 / 2 = 2, decimal part is cut)
- %  remainder   (5 % 2 = 1)
- ++ increase by 1,     -- decrease by 1

  PREFIX  (++a, --a)   : change first, then use the value.
  POSTFIX (a++, a--)   : use the value first, then change.

  Example:
    int a = 5;
    int b = ++a;   // a becomes 6 first, then b = 6    (a = 6, b = 6)
    int c = a++;   // c gets 6 first, then a becomes 7 (a = 7, c = 6)


2. RELATIONAL OPERATORS  ( ==  !=  >  <  >=  <= )
---------------------------------------------------------------------
- They compare two values and give true or false.
- Example: 5 > 3 is true,  5 == 3 is false.
- Single = is for storing a value, double == is for comparing.


3. LOGICAL OPERATORS  ( &&  ||  ! )
---------------------------------------------------------------------
- &&  AND : true only if BOTH sides are true.
- ||  OR  : true if ANY ONE side is true.
- !   NOT : flips the value (true becomes false).

  Example:
    boolean a = true;
    boolean b = false;
    boolean c = a && b;   // false
    boolean d = a || b;   // true
    boolean e = !a;       // false

- Short-circuit: in a && b, if a is false, b is not checked at all.
  In a || b, if a is true, b is not checked at all.


4. ASSIGNMENT OPERATORS  ( =  +=  -=  *=  /=  %= )
---------------------------------------------------------------------
- =   stores a value in a variable.
- +=  is a short form:  a += 3  means  a = a + 3.
- Same idea for -=, *=, /=, %=.

  Example:
    int a = 5;
    a += 3;    // a = 8
    a *= 2;    // a = 16


5. BITWISE OPERATORS  ( &  |  ^  ~  <<  >>  >>> )
---------------------------------------------------------------------
- They work on the 0s and 1s of a number, bit by bit.

    int a = 5;   // binary 0101
    int b = 3;   // binary 0011

  &   AND  : 1 only if both bits are 1    0101 & 0011 = 0001  -> 1
  |   OR   : 1 if any bit is 1            0101 | 0011 = 0111  -> 7
  ^   XOR  : 1 only if bits are different 0101 ^ 0011 = 0110  -> 6
  ~   NOT  : flips every bit              ~5 = -6

- Shift operators:
  <<   LEFT SHIFT : moves bits left, fills with 0s.
                    Each shift doubles the number.   5 << 1 = 10
  >>   RIGHT SHIFT: moves bits right, keeps the sign bit.
                    Each shift halves the number.    5 >> 1 = 2
  >>>  UNSIGNED RIGHT SHIFT: moves bits right, always fills with 0.
                    Negative numbers become big positive numbers.


6. OPERATOR PRECEDENCE (WHO GOES FIRST)
---------------------------------------------------------------------
- Precedence = the order in which operators are worked out.
- Associativity = the direction used when operators have the same level
  (left to right, or right to left).

  Order (highest to lowest):
  1.  ( )  Parentheses                       - always first
  2.  a++  a--  (postfix)                    - left to right
  3.  ++a  --a  +  -  !  ~  (unary)          - right to left
  4.  *  /  %                                - left to right
  5.  +  -                                   - left to right
  6.  <<  >>  >>>                            - left to right
  7.  <  <=  >  >=                           - left to right
  8.  ==  !=                                 - left to right
  9.  &                                      - left to right
  10. ^                                      - left to right
  11. |                                      - left to right
  12. &&                                     - left to right
  13. ||                                     - left to right
  14. = += -= *= /= %=  (assignment)         - right to left

- Tip: if you are not sure, use ( ) to make the order clear.
- Example: 2 + 3 * 4 = 14 (multiply first), but (2 + 3) * 4 = 20.
short circuit in logical operators means that if the first condition is enough to determine the result, the second condition is not evaluated. For example, in the expression (a && b), if a is false, b will not be evaluated because the whole expression will be false regardless of b's value. Similarly, in (a || b), if a is true, b will not be evaluated because the whole expression will be true regardless of b's value.
use bitwise operator for short-circuiting in logical operations, you can use the bitwise AND (&) and OR (|) operators instead of the logical AND (&&) and OR (||) operators. The bitwise operators do not short-circuit, meaning they will evaluate both operands regardless of the first operand's value.

ternary opeartor are used to evaluate a condition and return one of two values based on whether the condition is true or false. The syntax is: condition ? value_if_true : value_if_false. For example, int result = (a > b) ? a : b; will assign the greater of a and b to result. 

=====================================================================
=======
public class lec6operator {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        // Example of short-circuiting with logical operators
        boolean result1 = (a < b) && (a++ > 0); // The second condition is not evaluated because the first condition is false
        System.out.println("Result of logical AND with short-circuiting: " + result1);

    }
}
/*
=====================================================================
                    JAVA OPERATORS (RECAP)
=====================================================================

1. ARITHMETIC OPERATORS  ( +  -  *  /  %  ++  -- )
---------------------------------------------------------------------
- +  add         -  subtract      *  multiply
- /  divide      (int / int gives int:  5 / 2 = 2, decimal part is cut)
- %  remainder   (5 % 2 = 1)
- ++ increase by 1,     -- decrease by 1

  PREFIX  (++a, --a)   : change first, then use the value.
  POSTFIX (a++, a--)   : use the value first, then change.

  Example:
    int a = 5;
    int b = ++a;   // a becomes 6 first, then b = 6    (a = 6, b = 6)
    int c = a++;   // c gets 6 first, then a becomes 7 (a = 7, c = 6)


2. RELATIONAL OPERATORS  ( ==  !=  >  <  >=  <= )
---------------------------------------------------------------------
- They compare two values and give true or false.
- Example: 5 > 3 is true,  5 == 3 is false.
- Single = is for storing a value, double == is for comparing.


3. LOGICAL OPERATORS  ( &&  ||  ! )
---------------------------------------------------------------------
- &&  AND : true only if BOTH sides are true.
- ||  OR  : true if ANY ONE side is true.
- !   NOT : flips the value (true becomes false).

  Example:
    boolean a = true;
    boolean b = false;
    boolean c = a && b;   // false
    boolean d = a || b;   // true
    boolean e = !a;       // false

- Short-circuit: in a && b, if a is false, b is not checked at all.
  In a || b, if a is true, b is not checked at all.


4. ASSIGNMENT OPERATORS  ( =  +=  -=  *=  /=  %= )
---------------------------------------------------------------------
- =   stores a value in a variable.
- +=  is a short form:  a += 3  means  a = a + 3.
- Same idea for -=, *=, /=, %=.

  Example:
    int a = 5;
    a += 3;    // a = 8
    a *= 2;    // a = 16


5. BITWISE OPERATORS  ( &  |  ^  ~  <<  >>  >>> )
---------------------------------------------------------------------
- They work on the 0s and 1s of a number, bit by bit.

    int a = 5;   // binary 0101
    int b = 3;   // binary 0011

  &   AND  : 1 only if both bits are 1    0101 & 0011 = 0001  -> 1
  |   OR   : 1 if any bit is 1            0101 | 0011 = 0111  -> 7
  ^   XOR  : 1 only if bits are different 0101 ^ 0011 = 0110  -> 6
  ~   NOT  : flips every bit              ~5 = -6

- Shift operators:
  <<   LEFT SHIFT : moves bits left, fills with 0s.
                    Each shift doubles the number.   5 << 1 = 10
  >>   RIGHT SHIFT: moves bits right, keeps the sign bit.
                    Each shift halves the number.    5 >> 1 = 2
  >>>  UNSIGNED RIGHT SHIFT: moves bits right, always fills with 0.
                    Negative numbers become big positive numbers.


6. OPERATOR PRECEDENCE (WHO GOES FIRST)
---------------------------------------------------------------------
- Precedence = the order in which operators are worked out.
- Associativity = the direction used when operators have the same level
  (left to right, or right to left).

  Order (highest to lowest):
  1.  ( )  Parentheses                       - always first
  2.  a++  a--  (postfix)                    - left to right
  3.  ++a  --a  +  -  !  ~  (unary)          - right to left
  4.  *  /  %                                - left to right
  5.  +  -                                   - left to right
  6.  <<  >>  >>>                            - left to right
  7.  <  <=  >  >=                           - left to right
  8.  ==  !=                                 - left to right
  9.  &                                      - left to right
  10. ^                                      - left to right
  11. |                                      - left to right
  12. &&                                     - left to right
  13. ||                                     - left to right
  14. = += -= *= /= %=  (assignment)         - right to left

- Tip: if you are not sure, use ( ) to make the order clear.
- Example: 2 + 3 * 4 = 14 (multiply first), but (2 + 3) * 4 = 20.
short circuit in logical operators means that if the first condition is enough to determine the result, the second condition is not evaluated. For example, in the expression (a && b), if a is false, b will not be evaluated because the whole expression will be false regardless of b's value. Similarly, in (a || b), if a is true, b will not be evaluated because the whole expression will be true regardless of b's value.
use bitwise operator for short-circuiting in logical operations, you can use the bitwise AND (&) and OR (|) operators instead of the logical AND (&&) and OR (||) operators. The bitwise operators do not short-circuit, meaning they will evaluate both operands regardless of the first operand's value.

ternary opeartor are used to evaluate a condition and return one of two values based on whether the condition is true or false. The syntax is: condition ? value_if_true : value_if_false. For example, int result = (a > b) ? a : b; will assign the greater of a and b to result. 

=====================================================================
>>>>>>> 66fb0f5330ac45db0ace0e88383a638f2fe8de4c
*/