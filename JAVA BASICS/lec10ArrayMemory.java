import java.util.Arrays;

/*
 * ARRAY MEMORY INTERNALS - easy language notes + runnable demos
 * Save as ArrayMemory.java, then Run in VS Code.
 *
 * Optional (see JVM instructions): in the terminal run
 *     javac ArrayMemory.java
 *     javap -c ArrayMemory
 * and look for the "newarray int" instruction.
 */
public class lec10ArrayMemory {

    public static void main(String[] args) {
        part1_whatHappensOnNewInt5();
        part2_stackVsHeap();
        part3_contiguousMemory();
        part4_indexingFormula();
        part5_whyO1();
        part6_bigO_and_performance();
        part7_cacheFriendly2D();
        part8_defaultValuesAndBounds();
        part9_objectArrays();
    }

    // ------------------------------------------------------------------
    // PART 1: What REALLY happens when you write  int[] arr = new int[5];
    // ------------------------------------------------------------------
    /*
     * Line:  int[] arr = new int[5];
     *
     * Step by step inside the JVM:
     *  1. JVM sees "new int[5]". Byte code instruction used: newarray int
     *  2. JVM asks the HEAP for one block of memory big enough for:
     *        - object header   (about 12 bytes: mark word + class pointer)
     *        - length field    (4 bytes, this is how arr.length works)
     *        - 5 ints          (5 x 4 = 20 bytes)
     *     Total = 36 bytes, JVM rounds up to a multiple of 8 -> 40 bytes
     *     (numbers are typical for 64-bit HotSpot with compressed pointers)
     *  3. JVM fills all 5 slots with ZERO (default value).
     *  4. JVM returns the ADDRESS (reference) of that block.
     *  5. That reference is stored in the variable "arr" (on the STACK).
     *
     * So: arr is NOT the array. arr is only a remote control to the array.
     */
    static void part1_whatHappensOnNewInt5() {
        System.out.println("=== PART 1: new int[5] ===");
        int[] arr = new int[5];
        System.out.println("Length stored in array header : " + arr.length);
        System.out.println("Contents (all zero by default): " + Arrays.toString(arr));
        System.out.println("Approx size on heap           : 12 header + 4 length + 20 data = 36 -> 40 bytes");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 2: Stack vs Heap
    // ------------------------------------------------------------------
    /*
     * STACK                               HEAP
     * - one per thread                    - one shared area for the whole program
     * - stores local variables,           - stores ALL objects, including arrays
     *   method calls, references          - managed by Garbage Collector (GC)
     * - very fast, auto cleaned when      - bigger, a little slower
     *   method ends                       - object removed by GC when no
     * - small (StackOverflowError)          reference points to it
     *                                     - can give OutOfMemoryError
     *
     *   STACK                     HEAP
     *   +-----------+             +----+----+----+----+----+
     *   | arr  ---------------->  | 0  | 0  | 0  | 0  | 0  |
     *   +-----------+             +----+----+----+----+----+
     *
     * Even a primitive array (int[]) lives on the heap because arrays are objects.
     */
    static void part2_stackVsHeap() {
        System.out.println("=== PART 2: Stack vs Heap ===");
        int x = 10;                 // primitive local variable -> STACK
        int[] arr = new int[3];     // arr (reference) -> STACK, array object -> HEAP

        int[] copy = arr;           // copies the REFERENCE only, not the array
        copy[0] = 99;
        System.out.println("x = " + x);
        System.out.println("arr[0] after copy[0]=99 -> " + arr[0] + "  (same heap object)");
        System.out.println("arr == copy ? " + (arr == copy));
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 3: Why contiguous memory?
    // ------------------------------------------------------------------
    /*
     * Contiguous = all elements sit side by side, no gaps.
     *
     *   address: 1000  1004  1008  1012  1016
     *   value  : [ 10 ][ 20 ][ 30 ][ 40 ][ 50 ]
     *
     * Reasons it is done this way:
     *  1. FAST ACCESS: address can be calculated with simple maths (Part 4).
     *  2. CPU CACHE: CPU loads a whole 64-byte "cache line" at once, so
     *     neighbours of arr[i] come for free (Part 7).
     *  3. NO EXTRA POINTERS: no memory wasted on links (unlike LinkedList).
     *
     * Price you pay:
     *  - Size is FIXED. To grow you must allocate a new bigger array and copy.
     *  - Needs one big free block. Insert/delete in the middle shifts elements.
     *
     * Note: Java language does not promise the physical layout, but HotSpot
     * JVM stores primitive arrays as one continuous block in practice.
     * The GC may MOVE the block, the reference is updated automatically.
     */
     static void part3_contiguousMemory() {
        System.out.println("=== PART 3: Contiguous memory (growing an array) ===");
        int[] small = {1, 2, 3};
        // "growing" = new bigger block + copy. The old block becomes garbage.
        int[] bigger = Arrays.copyOf(small, 6);
        System.out.println("Old array: " + Arrays.toString(small));
        System.out.println("New array: " + Arrays.toString(bigger));
        System.out.println("Same object? " + (small == bigger) + "  (no, a new block was allocated)");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 4: How indexing works (address formula)
    // ------------------------------------------------------------------
    /*
     * address of arr[i] = baseAddress + (i x sizeOfOneElement)
     * (the small header offset is also added by the JVM, ignore it for thinking)
     *
     * Example: int[] (4 bytes each), base = 1000
     *   arr[0] -> 1000 + 0x4 = 1000
     *   arr[3] -> 1000 + 3x4 = 1012
     *
     * That is why:
     *  - index starts at 0 (0 means "zero steps away from the start")
     *  - all elements must be the SAME type (same size)
     *
     * Before every access the JVM also checks:  0 <= i < length
     * If not true -> ArrayIndexOutOfBoundsException (instead of reading garbage
     * memory like C/C++ would). This is Java's safety feature.
     */
    static void part4_indexingFormula() {
        System.out.println("=== PART 4: Indexing formula ===");
        long base = 1000;       // pretend base address
        int size = 4;           // int = 4 bytes
        for (int i = 0; i < 5; i++) {
            System.out.println("address of arr[" + i + "] = " + base + " + (" + i + " x " + size + ") = " + (base + (long) i * size));
        }

        // Element sizes of primitive types:
        System.out.println("byte=1, short=2, char=2, int=4, float=4, long=8, double=8, boolean~1");

        try {
            int[] arr = new int[3];
            arr[3] = 5;         // invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 5: Why array access is O(1)
    // ------------------------------------------------------------------
    /*
     * O(1) = constant time = time does NOT depend on array size.
     *
     * arr[0] and arr[9_999_999] both need exactly the same work:
     *     one multiplication + one addition + one memory read
     * No searching, no walking through earlier elements.
     *
     * Compare: LinkedList.get(i) must start at the head and follow i links
     * -> O(n).
     */
    static void part5_whyO1() {
        System.out.println("=== PART 5: O(1) access demo ===");
        int[] arr = new int[50_000_000];    // ~200 MB, if memory error reduce this number
        arr[0] = 1;
        arr[arr.length - 1] = 2;

        long sum = 0;
        int repeat = 100_000_000;

        long t1 = System.nanoTime();
        for (int i = 0; i < repeat; i++) sum += arr[0];
        long first = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        for (int i = 0; i < repeat; i++) sum += arr[arr.length - 1];
        long last = System.nanoTime() - t2;

        System.out.println("Reading first element " + repeat + " times: " + first / 1_000_000 + " ms");
        System.out.println("Reading last  element " + repeat + " times: " + last / 1_000_000 + " ms");
        System.out.println("Almost same time -> position does not matter (sum=" + sum + ")");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 6: Performance implications (Big-O table)
    // ------------------------------------------------------------------
    /*
     * Operation                         Time     Why
     * ---------------------------------------------------------------
     * Read / write arr[i]               O(1)     address formula
     * Search unsorted                   O(n)     check one by one
     * Search sorted (binary search)     O(log n) halve the range each step
     * Insert / delete at END            O(1)     if free slot exists
     * Insert / delete at START/MIDDLE   O(n)     shift elements
     * Resize                            O(n)     allocate new + copy all
     *
     * Memory notes:
     *  - int[1_000_000]      ~ 4 MB   (values stored directly)
     *  - Integer[1_000_000]  ~ 4 MB of references + 1 million separate Integer
     *                          objects (~16 bytes each) -> much heavier and slower
     *    So prefer int[] over Integer[] when you can.
     */
    static void part6_bigO_and_performance() {
        System.out.println("=== PART 6: Performance (insert at start shifts everything) ===");
        int n = 200_000;
        int[] arr = new int[n];

        long t = System.nanoTime();
        for (int k = 0; k < 2_000; k++) {
            // "insert at start": shift all elements one step right -> O(n) each time
            System.arraycopy(arr, 0, arr, 1, n - 1);
            arr[0] = k;
        }
        System.out.println("2000 inserts at START : " + (System.nanoTime() - t) / 1_000_000 + " ms");

        t = System.nanoTime();
        for (int k = 0; k < 2_000; k++) {
            arr[k] = k;         // write at a known index -> O(1) each time
        }
        System.out.println("2000 writes by index  : " + (System.nanoTime() - t) / 1_000 + " microseconds");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 7: Cache friendliness (row-wise vs column-wise)
    // ------------------------------------------------------------------
    /*
     * A 2D array in Java is an ARRAY OF ARRAYS:
     *   grid -> [ref0][ref1][ref2] ...
     *             |     |     |
     *             v     v     v
     *           row0  row1   row2    (each row is contiguous, rows may be far apart)
     *
     * Row-wise loop  (grid[r][c], c changes fastest) -> walks memory in order
     *     -> CPU cache hits -> FAST
     * Column-wise loop (grid[r][c], r changes fastest) -> jumps between rows
     *     -> cache misses -> SLOWER
     *
     * Both are O(n*m), but real speed differs.
     */
    static void part7_cacheFriendly2D() {
        System.out.println("=== PART 7: Cache effect in 2D array ===");
        int size = 3000;                         // 3000 x 3000 ints ~ 36 MB
        int[][] grid = new int[size][size];
        long sum = 0;

        long t1 = System.nanoTime();
        for (int r = 0; r < size; r++)
            for (int c = 0; c < size; c++)
                sum += grid[r][c];               // row-wise
        long rowWise = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        for (int c = 0; c < size; c++)
            for (int r = 0; r < size; r++)
                sum += grid[r][c];               // column-wise
        long colWise = System.nanoTime() - t2;

        System.out.println("Row-wise    : " + rowWise / 1_000_000 + " ms");
        System.out.println("Column-wise : " + colWise / 1_000_000 + " ms");
        System.out.println("(column-wise is usually slower; exact numbers vary, sum=" + sum + ")");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 8: Default values + memory used
    // ------------------------------------------------------------------
    /*
     * JVM clears the new block, so you never see old garbage data.
     *   int/short/byte/long -> 0     double/float -> 0.0
     *   char -> '\u0000'             boolean -> false
     *   object types -> null
     */
    static void part8_defaultValuesAndBounds() {
        System.out.println("=== PART 8: Default values & heap usage ===");
        System.out.println("int[]     : " + Arrays.toString(new int[2]));
        System.out.println("double[]  : " + Arrays.toString(new double[2]));
        System.out.println("boolean[] : " + Arrays.toString(new boolean[2]));
        System.out.println("String[]  : " + Arrays.toString(new String[2]));

        Runtime rt = Runtime.getRuntime();
        long before = rt.totalMemory() - rt.freeMemory();
        int[] big = new int[10_000_000];         // about 40 MB
        long after = rt.totalMemory() - rt.freeMemory();
        System.out.println("Heap grew by about " + (after - before) / (1024 * 1024) + " MB after new int[10_000_000]");
        System.out.println("Max heap allowed : " + rt.maxMemory() / (1024 * 1024) + " MB");
        System.out.println("(big.length=" + big.length + ")");
        // new int[Integer.MAX_VALUE] would throw OutOfMemoryError
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PART 9: Arrays of objects (references, not values)
    // ------------------------------------------------------------------
    /*
     * String[] names = new String[3];
     *
     *   STACK            HEAP
     *   names ------>  [ ref ][ ref ][ ref ]     <- contiguous (just references)
     *                    |      |      |
     *                    v      v      v
     *                  "Ram"  "Sham"  null       <- objects live elsewhere on heap
     *
     * The array itself is contiguous, but the objects it points to are not
     * necessarily next to each other -> more cache misses than int[].
     */
    static void part9_objectArrays() {
        System.out.println("=== PART 9: Object arrays ===");
        String[] names = new String[3];
        names[0] = "Ram";
        names[1] = "Sham";
        System.out.println(Arrays.toString(names));    // [Ram, Sham, null]

        String[] other = names.clone();                // shallow copy: new array, SAME objects
        System.out.println("names == other ? " + (names == other));
        System.out.println("names[0] == other[0] ? " + (names[0] == other[0]));
        System.out.println();

        /*
         * QUICK SUMMARY
         *  - arr variable  -> stack (holds only an address)
         *  - array object  -> heap  (header + length + elements)
         *  - elements are side by side -> address = base + i * size
         *  - one multiply + one add -> O(1) access
         *  - JVM checks bounds on every access (safe, tiny cost)
         *  - fixed size: resize = new array + copy
         *  - loop in memory order (row-wise) for best speed
         */
    }
}