import java.util.Arrays;

/*
 * JAVA ARRAYS - BASIC TO ADVANCED (short notes + runnable code)
 * Save as lec9Array.java  |  Run in VS Code with the "Run" button above main
 *
 * KEY IDEAS
 * - Array = fixed-size container of SAME type values, index starts at 0
 * - Reference variable lives on stack, the array object lives on heap
 * - Defaults: int=0, boolean=false, objects/String=null
 * - length is a field (arr.length), NOT a method
 * - Bad index -> ArrayIndexOutOfBoundsException
 */
public class lec9Array {

    public static void main(String[] args) {
        oneDArray();
        twoDArray();
        jaggedArray();
        arraysUtility();
        referenceDemo();
        stringDemo();
    }

    // 1) 1-D ARRAY
    static void oneDArray() {
        System.out.println("=== 1-D Array ===");

        // type[] name = new type[size];
        int[] rollNums = new int[3];
        rollNums[0] = 101;
        rollNums[1] = 102;
        rollNums[2] = 103;
        System.out.println(rollNums[1]);        // 102
        System.out.println(rollNums.length);    // 3

        // Fill using a loop
        int[] filled = new int[3];
        int x = 101;
        for (int i = 0; i < filled.length; i++) {
            filled[i] = x++;
        }

        // Print using classic for loop
        for (int i = 0; i < filled.length; i++) {
            System.out.println(filled[i]);
        }

        // Print using for-each (simpler, no index)
        for (int val : filled) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Direct values (size is auto = 3)
        int[] direct = {101, 102, 103};
        System.out.println(direct.length);
    }

    // 2) 2-D ARRAY (array of arrays)
    // Logical view: rows x columns table
    // Memory view: marks -> [ref0, ref1, ref2], each ref -> its own 1-D array
    static void twoDArray() {
        System.out.println("\n=== 2-D Array ===");

        int[][] marks = new int[3][3];  // rows, cols
        marks[0][0] = 23; marks[0][1] = 25; marks[0][2] = 45;
        marks[1][0] = 34; marks[1][1] = 11; marks[1][2] = 90;
        marks[2][0] = 56; marks[2][1] = 23; marks[2][2] = 78;

        printMatrix(marks);

        // Shortcut with values
        int[][] m = {
            {12, 14, 56},
            {34, 45, 67},
            {45, 67, 78}
        };
        printMatrix(m);
    }

    static void printMatrix(int[][] arr) {
        for (int row = 0; row < arr.length; row++) {            // arr.length = rows
            for (int col = 0; col < arr[row].length; col++) {   // arr[row].length = cols of that row
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // 3) JAGGED ARRAY (each row has different length)
    static void jaggedArray() {
        System.out.println("=== Jagged Array ===");

        int[][] marks = new int[3][];   // only rows given
        marks[0] = new int[1];
        marks[1] = new int[2];
        marks[2] = new int[3];

        marks[0][0] = 23;
        marks[1][0] = 24; marks[1][1] = 90;
        marks[2][0] = 12; marks[2][1] = 78; marks[2][2] = 45;

        /*
            [23]
            [24] [90]
            [12] [78] [45]
        */
        printMatrix(marks);
    }

    // 4) java.util.Arrays helpers
    static void arraysUtility() {
        System.out.println("=== Arrays utility ===");

        int[] a = {5, 3, 9, 1};
        System.out.println(Arrays.toString(a));          // print 1-D

        Arrays.sort(a);                                  // sort
        System.out.println(Arrays.toString(a));          // [1, 3, 5, 9]

        int[] bigger = Arrays.copyOf(a, 6);              // copy (extra slots = 0)
        System.out.println(Arrays.toString(bigger));

        Arrays.fill(bigger, 7);                          // fill all with 7
        System.out.println(Arrays.toString(bigger));

        int[] c = {1, 3, 5, 9};
        System.out.println(a == c);                      // false (compares references)
        System.out.println(Arrays.equals(a, c));         // true  (compares contents)

        int[][] grid = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepToString(grid));   // print 2-D
    }

    // 5) Arrays are REFERENCE types
    static void referenceDemo() {
        System.out.println("\n=== Reference behaviour ===");

        int[] a = {1, 2, 3};
        int[] b = a;        // both point to SAME array
        b[0] = 99;
        System.out.println(a[0]);   // 99
    }

    // 6) Strings (bonus)
    static void stringDemo() {
        System.out.println("\n=== String ===");

        String firstName = "Abhay";
        String lastName = "Tripathi";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);   // Abhay Tripathi
    }

    /*
     * COMMON MISTAKES
     * - Size is fixed after creation (use ArrayList for dynamic size)
     * - Last valid index = length - 1
     * - Use i < length, not i <= length
     * - == compares references; use Arrays.equals for content
     * - Block comments cannot be nested (that was the error in your old file)
     */
}