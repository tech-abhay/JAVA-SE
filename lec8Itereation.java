/*
 * ============================================================
 *  LECTURE 8: ITERATION / LOOPS (code + notes in one file)
 * ============================================================
 *
 * WHAT IS ITERATION?
 *  Iteration = repeating a block of code again and again.
 *
 * WHY DO LOOPS EXIST?
 *  Without a loop, to print 1 to 100 you would write
 *  System.out.println() 100 times. A loop does it in 3 lines.
 *
 * The 3 loops in Java:
 *   1. for
 *   2. while
 *   3. do-while
 *
 * Every loop needs 3 things:
 *   - Start value        (int i = 1)
 *   - Condition          (i <= 10)   -> must be true/false
 *   - Update             (i++)       -> moves toward ending the loop
 */

public class lec8Itereation {

    public static void main(String[] args) {
        forLoop();
        whileLoop();
        doWhileLoop();
        whileVsDoWhile();
        infiniteLoopSafe();
        nestedLoop();
        loopVariations();
        typePromotion();
        breakStatement();
        breakInnerOuter();
        continueStatement();
        primeNumber();
        traceExample();
    }

    // ------------------------------------------------------------
    // 1. FOR LOOP
    // Structure:  for (start; condition; update) { body }
    //
    // Execution cycle:
    //   1) start runs ONCE
    //   2) condition is checked
    //   3) if true  -> body runs, then update runs, go back to step 2
    //      if false -> loop ends
    //
    // Use when you KNOW how many times to repeat.
    // ------------------------------------------------------------
    static void forLoop() {
        System.out.println("--- for loop (1 to 10) ---");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // 2. WHILE LOOP
    // Structure:  while (condition) { body }
    //
    // The condition is checked FIRST. If false at the start,
    // the body never runs.
    //
    // Use when you do NOT know how many times to repeat
    // (e.g., keep going until the user types "exit").
    // Remember to update the variable inside, or it never ends.
    // ------------------------------------------------------------
    static void whileLoop() {
        System.out.println("--- while loop (1 to 10) ---");
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // 3. DO-WHILE LOOP
    // Structure:  do { body } while (condition);   <- note the ;
    //
    // The body runs FIRST, then the condition is checked.
    // So the body runs AT LEAST ONCE, even if condition is false.
    // ------------------------------------------------------------
    static void doWhileLoop() {
        System.out.println("--- do-while loop (1 to 10) ---");
        int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 10);
        System.out.println();
    }

    // ------------------------------------------------------------
    // DIFFERENCE: while vs do-while
    // Here the condition is false from the start (x = 20, x < 10).
    //   while    -> prints nothing
    //   do-while -> prints once
    // ------------------------------------------------------------
    static void whileVsDoWhile() {
        System.out.println("--- while vs do-while ---");
        int x = 20;

        while (x < 10) {
            System.out.println("while: this never prints");
        }

        do {
            System.out.println("do-while: this prints once");
        } while (x < 10);
    }

    // ------------------------------------------------------------
    // INFINITE LOOP
    // A loop that never ends. It happens when:
    //   - the condition is always true  -> while (true)
    //   - you forget the update         -> i++ is missing
    //   - the update goes the wrong way -> i-- when it should be i++
    //   - for(;;) has no condition (empty = true)
    //
    // Examples (DON'T run these, they never stop):
    //   while (true) { ... }
    //   for (;;) { ... }
    //   int i = 1; while (i <= 10) { print(i); }   // forgot i++
    //
    // Infinite loops are sometimes useful (menus, servers),
    // but you then exit using 'break'. Safe example below.
    // ------------------------------------------------------------
    static void infiniteLoopSafe() {
        System.out.println("--- infinite loop stopped with break ---");
        int count = 1;
        while (true) {              // always true = infinite
            System.out.print(count + " ");
            if (count == 5) {
                break;              // the only way out
            }
            count++;
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // NESTED LOOP = a loop inside another loop.
    // Outer loop runs once, then the inner loop runs fully.
    // Then the outer goes to its next turn, and so on.
    //
    // Outer (i) = rows.  Inner (j) = stars in that row.
    //
    // Output:
    //  *
    //  *  *
    //  *  *  *
    //  *  *  *  *
    // ------------------------------------------------------------
    static void nestedLoop() {
        System.out.println("--- nested loop (star pattern) ---");
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println();   // go to next line after each row
        }
    }

    // ------------------------------------------------------------
    // VARIATIONS IN LOOPS
    // ------------------------------------------------------------
    static void loopVariations() {
        System.out.println("--- loop variations ---");

        // a) Counting backwards
        System.out.print("Backwards: ");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // b) Jumping by 2 (even numbers)
        System.out.print("Even numbers: ");
        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // c) Start outside the loop (start part left empty)
        System.out.print("Start outside: ");
        int k = 1;
        for (; k <= 5; k++) {
            System.out.print(k + " ");
        }
        System.out.println();

        // d) Update inside the body (update part left empty)
        System.out.print("Update inside: ");
        for (int i = 1; i <= 5; ) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // e) Two variables in one loop
        System.out.print("Two variables: ");
        for (int a = 1, b = 10; a <= b; a++, b--) {
            System.out.print("(" + a + "," + b + ") ");
        }
        System.out.println();

        // f) Loop with a char
        System.out.print("Letters: ");
        for (char c = 'a'; c <= 'e'; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // TYPE PROMOTION (inside loops)
    // In math, Java turns byte, short and char into int first.
    // So:  b + 1  is an INT, even if b is a byte.
    //
    //   byte b = 5;
    //   b = b + 1;     // ERROR: int cannot go into byte
    //   b = (byte)(b + 1);  // OK, with a cast
    //   b++;           // OK, ++ and += do the cast for you
    //
    // Careful: a byte only holds -128 to 127.
    // A loop like  for (byte b = 1; b <= 127; b++)  never ends,
    // because after 127 it wraps to -128 (overflow).
    // ------------------------------------------------------------
    static void typePromotion() {
        System.out.println("--- type promotion ---");

        byte b = 5;
        b++;                       // fine
        b += 2;                    // fine
        b = (byte) (b + 1);        // cast needed
        System.out.println("byte b = " + b);

        char c = 'A';
        int next = c + 1;          // char promoted to int -> 66
        System.out.println("'A' + 1 = " + next);
        System.out.println("(char)('A' + 1) = " + (char) (c + 1));  // B

        // Overflow demo: byte wraps around after 127
        byte big = 127;
        big++;
        System.out.println("127 + 1 in a byte = " + big);  // -128
    }

    // ------------------------------------------------------------
    // JUMP STATEMENTS
    // They move control from one place to another.
    //   break    -> exit the loop completely
    //   continue -> skip the rest of THIS turn, go to the next turn
    //   return   -> exit the whole method
    // ------------------------------------------------------------

    // BREAK
    // Internal working: when Java sees 'break', it leaves the
    // nearest loop (or switch) immediately and runs the next line
    // after it. In a nested loop it only leaves the INNER loop.
    //
    // Use cases: stop when something is found, exit infinite loops,
    // stop on bad input.
    static void breakStatement() {
        System.out.println("--- break ---");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;             // loop ends here
            }
            System.out.print(i + " ");   // prints 1 2 3 4
        }
        System.out.println();
    }

    // BREAK INNER vs BREAK OUTER (nested loops)
    //
    // A normal 'break' only leaves the INNER loop (the nearest one).
    // The outer loop keeps going with its next turn.
    //
    // To leave the OUTER loop from inside the inner loop, put a
    // LABEL (a name + colon) on the outer loop and write
    // 'break labelName;'. This ends BOTH loops at once.
    //
    // 'continue labelName;' works the same way: it skips the rest of
    // the inner loop and goes to the next turn of the OUTER loop.
    static void breakInnerOuter() {
        System.out.println("--- break inner vs break outer ---");

        // a) Normal break = breaks only the INNER loop
        System.out.println("Normal break (inner only):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    break;                 // leaves inner loop only
                }
                System.out.println("i=" + i + " j=" + j);
            }
        }
        // Output: i=1 j=1, i=2 j=1, i=3 j=1
        // The outer loop still ran 3 times.

        // b) Labeled break = breaks the OUTER loop
        System.out.println("Labeled break (outer):");
        outer:                             // label on the outer loop
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break outer;           // leaves BOTH loops
                }
                System.out.println("i=" + i + " j=" + j);
            }
        }
        // Output: i=1 j=1, i=1 j=2, i=1 j=3, i=2 j=1, then stops.

        // c) Labeled continue = skip to next turn of the OUTER loop
        System.out.println("Labeled continue (outer):");
        outer2:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue outer2;       // go to next i
                }
                System.out.println("i=" + i + " j=" + j);
            }
        }
        // Output: i=1 j=1, i=2 j=1, i=3 j=1
    }

    // CONTINUE
    // Internal working: when Java sees 'continue', it skips the
    // rest of the body and jumps to the UPDATE part (in a for loop)
    // or the CONDITION check (in while / do-while).
    //
    // Careful in while loops: put i++ BEFORE continue,
    // or you get an infinite loop.
    static void continueStatement() {
        System.out.println("--- continue ---");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;          // skip 5 only
            }
            System.out.print(i + " ");   // 1 2 3 4 6 7 8 9 10
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // PRIME NUMBER EXAMPLE
    //
    // Prime number = a number greater than 1 that can be divided
    // ONLY by 1 and itself.
    //   Prime:     2, 3, 5, 7, 11, 13
    //   Not prime: 4 (2x2), 6 (2x3), 9 (3x3), 1 (special case)
    //
    // Idea in simple words:
    //   1) Assume the number IS prime.
    //   2) Try dividing it by 2, 3, 4 ... up to its square root.
    //   3) If any number divides it with remainder 0, it is NOT prime.
    //      Stop at once (break).
    //   4) If nothing divided it, it is prime.
    //
    // Why only up to the square root?
    //   Divisors come in pairs. For 36: (2,18) (3,12) (4,9) (6,6).
    //   One number in every pair is <= square root, so checking
    //   up to the square root is enough. It saves time.
    // ------------------------------------------------------------
    static void primeNumber() {
        System.out.println("--- prime number ---");

        int n = 29;
        boolean isPrime = true;

        if (n <= 1) {
            isPrime = false;                 // 0 and 1 are not prime
        } else {
            for (int i = 2; i * i <= n; i++) {   // same as i <= sqrt(n)
                if (n % i == 0) {                // divides evenly
                    isPrime = false;
                    break;                       // no need to check more
                }
            }
        }
        System.out.println(n + (isPrime ? " is prime" : " is not prime"));

        // Print all primes from 1 to 30 (nested loop + break)
        System.out.print("Primes up to 30: ");
        for (int num = 2; num <= 30; num++) {
            boolean prime = true;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    // ------------------------------------------------------------
    // REAL EXECUTION FLOW TRACING (step by step)
    //
    // Code:
    //   int sum = 0;
    //   for (int i = 1; i <= 3; i++) {
    //       sum = sum + i;
    //   }
    //
    // Trace:
    //   Start:      sum = 0, i = 1
    //   Check 1<=3  true   -> sum = 0 + 1 = 1   -> i++ -> i = 2
    //   Check 2<=3  true   -> sum = 1 + 2 = 3   -> i++ -> i = 3
    //   Check 3<=3  true   -> sum = 3 + 3 = 6   -> i++ -> i = 4
    //   Check 4<=3  false  -> loop ends
    //   Result: sum = 6
    //
    // Tip: write a table of variable values like this on paper.
    // It is the best way to understand any loop.
    // ------------------------------------------------------------
    static void traceExample() {
        System.out.println("--- trace example ---");
        int sum = 0;
        for (int i = 1; i <= 3; i++) {
            sum = sum + i;
            System.out.println("i = " + i + ", sum = " + sum);
        }
        System.out.println("Final sum = " + sum);
    }
}

/*
 * ============================================================
 *  QUICK SUMMARY
 * ============================================================
 *
 *  | Loop     | Condition checked | Runs at least once? | Use when                 |
 *  |----------|-------------------|---------------------|--------------------------|
 *  | for      | Before body       | No                  | Count is known           |
 *  | while    | Before body       | No                  | Count is unknown         |
 *  | do-while | After body        | Yes                 | Must run once (menus)    |
 *
 *  - Infinite loop : condition never becomes false.
 *  - Nested loop   : inner loop finishes fully for each outer turn.
 *  - break         : leave the loop completely.
 *  - break label   : leave the OUTER loop (label the outer loop first).
 *  - continue      : skip this turn, go to the next one.
 *  - continue label: skip to the next turn of the OUTER loop.
 *  - return        : leave the whole method.
 *  - Type promotion: byte, short, char become int in math.
 *                    Use b++ / b += 1 or a cast to put them back.
 */
                                                        