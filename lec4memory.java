public class lec4memory {
    public static void main(String[] args) {
        
    }
}
/*
=====================================================================
        NUMBER STORAGE RECAP (VERY EASY WORDS)
=====================================================================

1. NEGATIVE NUMBERS (2's COMPLEMENT)
---------------------------------------------------------------------
- Computer only knows 0 and 1, so it needs a trick to store minus (-).
- The trick is 2's complement: flip all bits, then add 1.
- First bit tells the sign: 0 = plus (+), 1 = minus (-).

2. HOW TO FIND -5 (8 bits)
---------------------------------------------------------------------
- Step 1: Write 5 in binary       ->  00000101
- Step 2: Flip every bit          ->  11111010
- Step 3: Add 1                   ->  11111011   (this is -5)

3. WHY 2's COMPLEMENT IS USED
---------------------------------------------------------------------
- The computer can add and subtract with the same simple circuit.
- There is only one zero (no +0 and -0 confusion).
- If a number goes past the max, it goes round to the min (like a clock).

4. FLOAT / DOUBLE (DECIMAL NUMBERS)
---------------------------------------------------------------------
- A decimal number is stored in 3 parts: Sign, Exponent, Mantissa.
- Sign     = plus or minus.
- Exponent = where the decimal point sits (big or small number).
- Mantissa = the actual digits of the number.
- float uses 32 bits, double uses 64 bits.

5. NORMALIZATION (MAKING IT NEAT)
---------------------------------------------------------------------
- Number is written in a neat form like 1.xxxx x 2^power.
- Same as scientific notation: 5000 = 5 x 10^3.
- The first 1 is always the same, so it is not stored (saves space).

6. BIAS (WHY WE ADD A NUMBER TO THE EXPONENT)
---------------------------------------------------------------------
- Exponent can be negative, but we want to store it without a sign.
- So we add a fixed number: float adds 127, double adds 1023.
- Example: exponent 3 is stored as 3 + 127 = 130.

7. SPECIAL CASES
---------------------------------------------------------------------
- Normal number : the usual case, stored as explained above.
- Zero          : the number 0.0 (both +0.0 and -0.0 exist).
- Infinity      : result of 1 / 0.0 (too big to store).
- NaN           : "Not a Number", result of 0.0 / 0.0.

8. WHY EXACT VALUE IS NOT ALWAYS STORED
---------------------------------------------------------------------
- Some decimals cannot be written fully in binary, like 0.1.
- Same as 1/3 = 0.3333... in decimal, it never ends.
- Computer has limited space, so it stores the nearest value.

9. PRECISION ERROR (SMALL MISTAKES)
---------------------------------------------------------------------
- Example: 0.1 + 0.2 gives 0.30000000000000004, not 0.3.
- It happens because of the "nearest value" in point 8.
- Do not compare decimals with ==. Check if they are very close.
- For money, use BigDecimal, not float or double.
=====================================================================
*/