/*
 * ============================================================
 *  LECTURE 11 : FUNCTIONS (METHODS) IN JAVA
 *  File name must be: lec11Functions.java
 *  Run in VS Code: click "Run" above main(), or in terminal:
 *      javac lec11Functions.java
 *      java lec11Functions
 * ============================================================
 *
 *  TOPICS:
 *   1. What is a Function?
 *   2. Why do we need Functions?
 *   3. Types of Functions (4 types)
 *   4. How to define a Function (syntax)
 *   5. Understanding main method
 *   6. Function Overloading (compile-time polymorphism)
 *   7. Function Chaining
 *   8. Recursion
 *   9. BONUS: pass by value, varargs
 */

public class lec11Functions {

    // ========================================================
    // 5. UNDERSTANDING THE MAIN METHOD
    // ========================================================
    // public static void main(String[] args)
    //
    //  public  -> JVM (Java's engine) is outside our class, so it must be able to access it.
    //  static  -> JVM calls main WITHOUT creating an object of the class.
    //  void    -> main returns nothing to JVM.
    //  main    -> fixed name. JVM looks for exactly this name to start the program.
    //  String[] args -> command line arguments (java Program hello 5 -> args = {"hello","5"}).
    //
    // Program execution ALWAYS starts from main().
    // ========================================================
    public static void main(String[] args) {

        System.out.println("===== 3. TYPES OF FUNCTIONS =====");
        greet();                               // Type 1
        sayHello("Rahul");                     // Type 2
        int n = getNumber();                   // Type 3
        System.out.println("getNumber gave: " + n);
        int result = multiply(10, 9);          // Type 4
        System.out.println("multiply(10,9) = " + result);

        System.out.println("\n===== 6. OVERLOADING =====");
        System.out.println(sum(2, 3));         // sum(int,int)          -> 5
        System.out.println(sum(2, 3, 4));      // sum(int,int,int)      -> 9
        System.out.println(sum(2.5, 3.7));     // sum(double,double)    -> 6.2
        System.out.println(sum(5, 3.5));       // int is auto-converted to double -> 8.5
        greet("Aman", 20);                     // (String,int)
        greet(20, "Aman");                     // (int,String) - ORDER of types also counts

        System.out.println("\n===== 7. CHAINING =====");
        // (a) Nested calls: output of one function becomes input of another
        int chained = multiply(sum(2, 3), sum(1, 1));   // multiply(5, 2) = 10
        System.out.println("Nested call result = " + chained);

        // (b) Method chaining on an object (return this)
        Calculator calc = new Calculator();
        int answer = calc.add(10).subtract(3).multiply(4).getResult(); // ((10-3)*4)=28
        System.out.println("Calculator chain result = " + answer);

        // Real example you already use: StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Hello").append(" ").append("Java").append("!");
        System.out.println(sb);

        System.out.println("\n===== 8. RECURSION =====");
        countDown(5);
        System.out.println("Factorial of 5 = " + factorial(5));
        System.out.println("Sum of 1 to 10 = " + sumToN(10));
        System.out.println("2 ^ 8 = " + power(2, 8));
        System.out.print("Fibonacci (first 10): ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        System.out.println("Reverse of 'hello' = " + reverse("hello"));
        System.out.println("Digit sum of 1234 = " + digitSum(1234));

        System.out.println("\n===== 9. BONUS =====");
        int x = 10;
        changeValue(x);
        System.out.println("x after changeValue = " + x);   // still 10

        int[] arr = {1, 2, 3};
        changeArray(arr);
        System.out.println("arr[0] after changeArray = " + arr[0]); // 99

        System.out.println("Varargs sum = " + total(1, 2, 3, 4, 5));
    }

    // ========================================================
    // 1. WHAT IS A FUNCTION?
    // ========================================================
    // A function (called "method" in Java) is a named block of code
    // that does ONE specific job. You write it once, and use it
    // (call it) as many times as you want.
    //
    // Real life example: a coffee machine.
    //   You press a button (call), give coffee beans (input),
    //   and get coffee (output). You don't care how it works inside.
    //
    // ========================================================
    // 2. WHY DO WE NEED FUNCTIONS?
    // ========================================================
    //  1. Reusability  -> write once, use many times (no copy-paste).
    //  2. Readability  -> main() stays clean: calculateSalary() is clear.
    //  3. Easy debugging -> bug in one place? fix only that function.
    //  4. Modularity   -> big problem is broken into small pieces.
    //  5. Maintainability -> change logic at one place only.
    //
    // ========================================================
    // 4. HOW TO DEFINE A FUNCTION (SYNTAX)
    // ========================================================
    //
    //   accessModifier  static  returnType  functionName ( parameters ) {
    //        // body
    //        return value;   // only if returnType is not void
    //   }
    //
    //   static int multiply(int a, int b) { return a * b; }
    //
    //   - static      : we can call it from main directly (no object needed).
    //   - returnType  : type of value given back (int, String, void = nothing).
    //   - parameters  : inputs the function receives (a, b are "parameters").
    //   - arguments   : actual values you pass while calling: multiply(10, 9)
    //                   (10 and 9 are "arguments").
    //
    // ========================================================
    // 3. TYPES OF FUNCTIONS (based on input and output)
    // ========================================================

    // ---- TYPE 1: NO input, NO output ----
    static void greet() {
        System.out.println("hello");
        return; // optional in void function
    }

    // ---- TYPE 2: INPUT, NO output ----
    static void sayHello(String name) {
        System.out.println("Hello " + name);
    }

    // ---- TYPE 3: NO input, OUTPUT ----
    static int getNumber() {
        return 10;
    }

    // ---- TYPE 4: INPUT and OUTPUT ----
    static int multiply(int a, int b) {
        return a * b;
    }

    // Other kinds of functions (just for knowledge):
    //   * Predefined / built-in : Math.max(), Math.sqrt(), System.out.println()
    //   * User-defined          : the ones we write ourselves (above)
    //   * Static                : belongs to the class, call directly
    //   * Non-static (instance) : needs an object -> obj.method()

    // ========================================================
    // 6. FUNCTION OVERLOADING (Compile-Time Polymorphism)
    // ========================================================
    // Same function NAME, but DIFFERENT PARAMETERS
    // (different count, different type, or different order of types).
    //
    // The compiler decides which one to call at COMPILE TIME,
    // that's why it is called compile-time polymorphism.
    //
    // IMPORTANT: Changing ONLY the return type is NOT overloading
    // (compiler gives error).
    //   static int    sum(int a, int b)  {...}
    //   static double sum(int a, int b)  {...}   // ERROR!
    // ========================================================

    // Different NUMBER of parameters
    static int sum(int a, int b) {
        return a + b;
    }

    static int sum(int a, int b, int c) {
        // NOTE: in your original code this was (a+b) -> c was ignored (bug).
        return a + b + c;
    }

    // Different TYPE of parameters
    // (original code cast to int, which loses decimals: 2.5+3.7=6.2 became 6)
    static double sum(double a, double b) {
        return a + b;
    }

    // Different ORDER of parameter types
    static void greet(String name, int age) {
        System.out.println("Hi " + name + ", your age is " + age);
    }

    static void greet(int age, String name) {
        System.out.println("Hi " + name + ", your age is " + age + " (int first)");
    }

    // ========================================================
    // 7. FUNCTION CHAINING
    // ========================================================
    // Calling one function after another in a single line.
    //
    // Style A (nested):   multiply( sum(2,3), sum(1,1) )
    //     inner functions run first, results go to outer function.
    //
    // Style B (method chaining): obj.add(10).subtract(3).multiply(4)
    //     each method returns the SAME object ("return this"),
    //     so the next method can be called on it immediately.
    // ========================================================
    static class Calculator {
        private int result = 0;

        Calculator add(int n) {
            result += n;
            return this;      // returning the same object makes chaining possible
        }

        Calculator subtract(int n) {
            result -= n;
            return this;
        }

        Calculator multiply(int n) {
            result *= n;
            return this;
        }

        int getResult() {
            return result;
        }
    }

    // ========================================================
    // 8. RECURSION
    // ========================================================
    // Recursion = a function that calls ITSELF.
    //
    // Every recursive function needs 2 things:
    //   1. BASE CASE      -> when to STOP (otherwise StackOverflowError).
    //   2. RECURSIVE CASE -> call itself with a SMALLER problem.
    //
    // Example: factorial(4)
    //   factorial(4) = 4 * factorial(3)
    //                = 4 * 3 * factorial(2)
    //                = 4 * 3 * 2 * factorial(1)
    //                = 4 * 3 * 2 * 1           <- base case reached
    //                = 24
    //
    // Calls are stored in the "call stack" and come back (unwind) in reverse order.
    // ========================================================

    // Simple: print 5 4 3 2 1
    static void countDown(int n) {
        if (n == 0) {                 // base case
            System.out.println("Done!");
            return;
        }
        System.out.print(n + " ");
        countDown(n - 1);             // recursive case
    }

    // n! = n * (n-1)!
    static int factorial(int n) {
        if (n == 0 || n == 1) return 1;     // base case
        return n * factorial(n - 1);
    }

    // 1 + 2 + ... + n
    static int sumToN(int n) {
        if (n == 0) return 0;
        return n + sumToN(n - 1);
    }

    // a ^ b
    static int power(int a, int b) {
        if (b == 0) return 1;
        return a * power(a, b - 1);
    }

    // Fibonacci: 0 1 1 2 3 5 8 13 ...
    // fib(n) = fib(n-1) + fib(n-2)   (calls itself TWICE)
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    // Reverse a string: reverse("hello") = reverse("ello") + "h"
    static String reverse(String s) {
        if (s.isEmpty()) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }

    // Sum of digits: 1234 -> 4 + digitSum(123)
    static int digitSum(int n) {
        if (n == 0) return 0;
        return (n % 10) + digitSum(n / 10);
    }

    // Recursion vs Loop:
    //   Recursion -> short and elegant code, but uses extra memory (stack).
    //   Loop      -> faster and memory friendly.
    //   Use recursion for trees, backtracking, divide & conquer problems.

    // ========================================================
    // 9. BONUS (ADVANCED BASICS)
    // ========================================================

    // Java is ALWAYS "pass by value".
    // For primitives (int, double...): a COPY is sent, original is safe.
    static void changeValue(int x) {
        x = 100;                      // changes only the copy
    }

    // For objects/arrays: a copy of the REFERENCE (address) is sent,
    // so both point to the same array -> changes are visible outside.
    static void changeArray(int[] arr) {
        arr[0] = 99;
    }

    // Varargs: accept any number of arguments (it behaves like an array inside)
    static int total(int... nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }
}

/*
 * ============================================================
 *  QUICK SUMMARY
 * ============================================================
 *  Function     : named block of code that does one job.
 *  Why          : reuse, clean code, easy debugging.
 *  4 Types      : (no in, no out) (in, no out) (no in, out) (in, out)
 *  main         : entry point -> public static void main(String[] args)
 *  Overloading  : same name, different parameters (not just return type).
 *  Chaining     : f(g(x)) or obj.a().b().c() using "return this".
 *  Recursion    : function calls itself; needs a BASE CASE to stop.
 *
 *  PRACTICE:
 *   1. Write isEven(int n) returning boolean.
 *   2. Write max(int a, int b, int c).
 *   3. Write a recursive function to count digits of a number.
 *   4. Write a recursive function to check palindrome string.
 * ============================================================
LOCAL VARIABLE IN BRACES , GLOABAL VARIABLES! 
*/
