/*
 * ============================================================
 *  LECTURE 7: FLOW OF CONTROL (code + notes in one file)
 * ============================================================
 *
 * Flow of control = deciding which lines run, and in what order.
 *
 * There are 3 types:
 *
 * 1. Selection statements (make a choice)
 *      - if
 *      - if-else
 *      - if-else-if ladder
 *      - switch
 *
 * 2. Iteration statements (repeat code)
 *      - while
 *      - do-while
 *      - for
 *
 * 3. Jump statements (move control to another part of the program)
 *      - break, continue, return
 *
 * Run this file: every example below runs, one after another.
 */

public class lec7FlowOfControl {

    public static void main(String[] args) {
        normalIfElse();
        ifElseIfLadder();
        switchExample();
    }

    // ------------------------------------------------------------
    // 1. Normal if-else
    // Checks ONE condition. If true -> first block, else -> second.
    // ------------------------------------------------------------
    static void normalIfElse() {
        System.out.println("--- if-else ---");
        int i = 5;
        if (i == 5) {
            System.out.println("i is 5");
        } else {
            System.out.println("i is not 5");
        }
    }

    // ------------------------------------------------------------
    // 2. if-else-if ladder
    // Checks conditions one by one, from top to bottom.
    // The first true condition runs, the rest are skipped.
    // Here we print a message based on the age range.
    // ------------------------------------------------------------
    static void ifElseIfLadder() {
        System.out.println("--- if-else-if ladder ---");
        int age = 45;
        if (age > 80) {
            System.out.println("you are too old");
        } else if (age > 60) {
            System.out.println("you are senior citizen");
        } else if (age > 40) {
            System.out.println("you are middle aged");   // 45 prints this
        } else if (age > 20) {
            System.out.println("you are young");
        } else {
            System.out.println("you are a kid");
        }
    }

    // ------------------------------------------------------------
    // 3. switch statement
    // Compares ONE value against many fixed cases.
    //
    // Rules:
    //  - Allowed types: byte, short, char, int, String, enum
    //    (NOT boolean, long, float, double)
    //  - 'break' stops Java from running the next cases too.
    //    Without break you get "fall-through".
    //  - 'default' runs when no case matches.
    // ------------------------------------------------------------
    static void switchExample() {
        System.out.println("--- switch ---");
        int day = 4;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");   // day = 4 prints this
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }
    }
}

/*
 * ============================================================
 *  NOTES
 * ============================================================
 *
 * WHY USE SWITCH?
 *  - Cleaner and easier to read when checking one value against
 *    many fixed options.
 *  - Can be faster than if-else when there are many cases,
 *    because it uses a JUMP TABLE.
 *
 * WHAT IS A JUMP TABLE?
 *  - Java jumps straight to the matching case.
 *  - if-else checks each condition one by one until one matches.
 *  - Think of it like opening a page using the index, instead
 *    of flipping through every page.
 *  - Two kinds inside the bytecode:
 *      tableswitch  -> case values close together (1,2,3,4,5)
 *      lookupswitch -> case values spread apart / sparse (1,50,900)
 *
 * DIFFERENCE BETWEEN SWITCH AND IF-ELSE
 *
 *  | Point       | switch                         | if-else                        |
 *  |-------------|--------------------------------|--------------------------------|
 *  | Checks      | One value vs many cases        | Any conditions (>, <, &&, ||)  |
 *  | Data types  | byte, short, char, int,        | Anything giving true/false     |
 *  |             | String, enum                   |                                |
 *  | Speed       | Can be faster (jump table)     | Checks one by one              |
 *  | Best for    | Many fixed values              | Ranges and complex conditions  |
 *
 * LIMITATIONS OF SWITCH
 *  - Cannot use boolean, long, float or double.
 *  - Evaluates only a single expression.
 *  - Many cases can make it long and hard to read.
 *
 * JDK NOTES
 *  - JDK = Java Development Kit. It has the compiler, the runtime
 *    (JRE) and other tools needed to build and run Java programs.
 *  - JDK 7 released in 2011. JDK 8 released in 2014.
 *  - JDK 8 added lambda expressions, the Stream API and the new
 *    Date and Time API.
 *
 * HOW JAVA RUNS YOUR CODE
 *  Source code --> Bytecode (.class) --> JVM --> Machine code
 *
 * QUICK SUMMARY
 *  - if-else       : for ranges and complex conditions
 *  - switch        : one value vs many fixed options
 *  - break         : stops the switch from running extra cases
 *  - default       : runs when nothing matches
 */