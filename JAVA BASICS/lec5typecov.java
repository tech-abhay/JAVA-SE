public class lec5typecov {
    public static void main(String[] args) {
        // int n = 500;
        // byte b;
        // b = n; // This will cause a compile-time error because int cannot be
        // implicitly converted to byte
        // b = (byte)n; // Explicit casting to convert int to byte
        // System.out.println("Value of b after casting: " + b);

        // there is truncate of data because byte can only hold values from -128 to 127,
        // so the value of b will be -12 after casting
        float f = 10.5f;// this is the truncating converiosn example where the float value is converted
                        // to int value and the decimal part is truncated
        int i = (int) f; // Explicit casting to convert float to int
        System.out.println("Value of i after casting: " + i); // Output will be
    }
}
/*
 * type conversion (casting) recap
 * ---------------------------------------------------------------------
 * type conversion is the process of converting a value from one data type to
 * another.
 * 1. IMPLICIT TYPE CONVERSION (WIDENING)
 * ---------------------------------------------------------------------
 * - Happens automatically when a smaller data type is converted to a larger
 * data type.
 * - Example: int to long, float to double.
 * 2. EXPLICIT TYPE CONVERSION (NARROWING)
 * ---------------------------------------------------------------------
 * - Happens when a larger data type is converted to a smaller data type.
 * - Requires explicit casting using parentheses.
 * ---------------------------------------------------------------------
 * 3 . Truncate conversion is when a larger data type is converted to a smaller
 * data type, and the value exceeds the range of the smaller data type,
 * resulting in loss of data.
 * example of truncate conversion is shown in the code above where an int value
 * of 500 is cast to a byte, resulting in a value of -12 due to overflow.
 * 
 * AUTOMATIC TYPE PROMOTION
 * ---------------------------------------------------------------------
 * the the autmatic typepromotion is the process of automatically converting a
 * smaller data type to a larger data type during arithmetic operations to
 * prevent data loss.
 * rule for type promotion in arithmetic operations:
 * 1. If either operand is of type double, the other is converted to double.
 * 2. If either operand is of type float, the other is converted to float.
 * 3. If either operand is of type long, the other is converted to long.
 * 4. If both operands are of type int, the result is of type int.
 * 
 */