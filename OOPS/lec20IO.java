/*
 * ============================================================
 *  LECTURE 20 : JAVA I/O (INPUT / OUTPUT) AND STREAMS
 *  File name must be: lec20IO.java
 *  Run: javac lec20IO.java  ->  java lec20IO
 * ============================================================
 *
 *  TOPICS (to the point):
 *   1. System class: System.out, System.err, System.in
 *   2. How System.out.println() works inside
 *   3. What is a stream
 *   4. InputStream / OutputStream hierarchy (from your notes)
 *   5. System.in.read()
 *   6. InputStream vs Reader (bytes vs characters)
 *   7. InputStreamReader and BufferedReader
 *   8. Limits of BufferedReader, why Scanner exists
 *   9. Scanner vs BufferedReader
 *  10. Interview Q&A
 *
 *  This file runs WITHOUT typing anything for sections 1-9, because
 *  I feed "fake keyboard input" using ByteArrayInputStream.
 *  At the end you will get a real prompt to type your name (your original code).
 */

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class lec20IO {

    // ========================================================
    // 1. THE System CLASS
    // ========================================================
    // System is a final class in java.lang (no import needed).
    // It has 3 public static variables:
    //
    //   System.in   -> type InputStream  -> keyboard (standard input)
    //   System.out  -> type PrintStream  -> screen   (standard output)
    //   System.err  -> type PrintStream  -> screen   (standard ERROR output)
    //
    // So  System.out.println("hi")  means:
    //   System        : the class
    //   out           : a static PrintStream object inside it
    //   println("hi") : a method of that PrintStream object
    // ========================================================

    static void demoSystemOutAndErr() {
        System.out.println("===== 1. System.out and System.err =====");

        System.out.println("Class of System.out : " + System.out.getClass().getName());

        // You can keep System.out in your own variable, it is just an object.
        PrintStream ps = System.out;
        ps.println("println  : prints and moves to the next line");
        ps.print("print    : stays on the same line. ");
        ps.println();
        ps.printf("printf   : formatted -> name=%s, marks=%d, avg=%.2f%n", "Abhay", 90, 88.456);

        // System.err is a SECOND output channel, meant for ERROR messages.
        // Why separate? You can redirect normal output to a file and still see
        // errors on screen:   java Program > output.txt     (errors still appear)
        // IDEs usually show System.err text in red.
        System.err.println("This line goes to System.err (error stream)");

        // Streams are just objects, so we can REDIRECT them.
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));       // output now goes into memory
        System.out.println("this text is captured, not shown");
        System.setOut(original);                        // restore the screen
        System.out.println("Captured text was: " + captured.toString().trim());
    }

    // ========================================================
    // 3. WHAT IS A STREAM?
    // ========================================================
    // A stream = a flow of data between a SOURCE and a DESTINATION.
    //   Source / destination can be: console, file, memory, network.
    //   InputStream  : data comes IN to your program  (read)
    //   OutputStream : data goes OUT of your program  (write)
    //
    // Two families:
    //   Byte streams      (InputStream / OutputStream) : raw 8-bit bytes. Any data: images, pdf, text.
    //   Character streams (Reader / Writer)            : 16-bit characters. For TEXT.
    //
    // 4. HIERARCHY (from your notes)  both top classes are ABSTRACT
    //
    //   InputStream (abstract)              OutputStream (abstract)
    //     |- FileInputStream                  |- FileOutputStream
    //     |- ByteArrayInputStream             |- ByteArrayOutputStream
    //     |- BufferedInputStream              |- BufferedOutputStream
    //     |- DataInputStream                  |- PrintStream   (System.out is this)
    //
    //   Abstract = you cannot do  new InputStream(); you use its children.
    //   Two kinds of child:
    //     Source streams : talk to a real place  (File..., ByteArray...)
    //     Wrapper streams: add extra power on top of another stream
    //                      (Buffered... = speed, Data... = int/double/String,
    //                       PrintStream = print/println/printf)
    // ========================================================

    static void demoByteStreams() throws IOException {
        System.out.println("\n===== 3 and 4. Stream classes in action =====");

        // ---- ByteArrayInputStream: reads from a byte[] in memory ----
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[] {65, 66, 67});
        int b;
        System.out.print("ByteArrayInputStream read: ");
        while ((b = in.read()) != -1) {                  // -1 means "no more data"
            System.out.print((char) b + "(" + b + ") ");
        }
        System.out.println();

        // ---- ByteArrayOutputStream: collects written bytes in memory ----
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write(72);                                   // 72 = 'H'
        out.write("ello".getBytes());                    // write many bytes
        System.out.println("ByteArrayOutputStream holds: " + new String(out.toByteArray()));

        // ---- BufferedInputStream: wrapper, reads a big chunk at once ----
        BufferedInputStream bis = new BufferedInputStream(
                new ByteArrayInputStream("BufferedStream".getBytes()));
        byte[] chunk = new byte[8];
        int count = bis.read(chunk);                     // reads up to 8 bytes in one call
        System.out.println("BufferedInputStream read " + count + " bytes: "
                + new String(chunk, 0, count));

        // ---- DataOutputStream / DataInputStream: write and read Java types ----
        ByteArrayOutputStream raw = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(raw);
        dos.writeInt(2026);
        dos.writeDouble(99.5);
        dos.writeUTF("Abhay");
        DataInputStream dis = new DataInputStream(new ByteArrayInputStream(raw.toByteArray()));
        // IMPORTANT: read in the SAME ORDER as written
        System.out.println("DataInputStream got: " + dis.readInt() + ", "
                + dis.readDouble() + ", " + dis.readUTF());

        // ---- FileOutputStream / FileInputStream: real file on disk ----
        File temp = File.createTempFile("lec20", ".txt");
        temp.deleteOnExit();                             // cleaned up automatically
        // try-with-resources closes the stream for us, even if an error happens
        try (FileOutputStream fos = new FileOutputStream(temp);
             BufferedOutputStream bos = new BufferedOutputStream(fos)) {
            bos.write("Hello from a file!".getBytes());
        }
        try (FileInputStream fis = new FileInputStream(temp)) {
            System.out.println("FileInputStream read back: " + new String(fis.readAllBytes()));
        }
    }

    // ========================================================
    // 5. System.in.read()
    // ========================================================
    // System.in is an InputStream, so it only knows BYTES.
    //   read() gives ONE byte as an int (0 to 255), or -1 at the end.
    //   Type 'A' -> you get 65.  Press Enter -> you get 10 (and 13 first on Windows).
    // To use it as a letter you must cast:  (char) System.in.read()
    // To read a whole word or number you must collect bytes yourself. Painful!
    //
    // Real usage (needs typing, so it is in interactiveSystemInRead() below):
    //     int b = System.in.read();
    //     System.out.println((char) b);
    // Here we use fake input so the file runs by itself:
    // ========================================================
    static void demoSystemInRead() throws IOException {
        System.out.println("\n===== 5. System.in.read() idea =====");
        InputStream fakeKeyboard = new ByteArrayInputStream("Hi\n".getBytes());
        int b;
        while ((b = fakeKeyboard.read()) != -1) {
            System.out.println("byte = " + b + "  char = " + (b == 10 ? "\\n (Enter key)" : String.valueOf((char) b)));
        }
    }

    // ========================================================
    // 6. InputStream vs Reader
    // ========================================================
    // InputStream : reads BYTES.       Reader : reads CHARACTERS.
    // Why do we need Reader?  Text is not always 1 byte per letter.
    //   English letter 'A'      = 1 byte  in UTF-8
    //   Hindi letter (like 'न')  = 3 bytes in UTF-8
    // Reading byte by byte would cut a Hindi letter in pieces.
    // A Reader joins the bytes using a CHARSET (like UTF-8) and gives whole characters.
    //
    // 7. InputStreamReader = the BRIDGE: bytes -> characters.
    //    BufferedReader    = a wrapper on a Reader that adds a BUFFER (speed)
    //                        and the handy readLine() method.
    //
    //    Standard chain for the keyboard:
    //      keyboard -> System.in (bytes) -> InputStreamReader (chars) -> BufferedReader (lines)
    //    new BufferedReader(new InputStreamReader(System.in));
    // ========================================================
    static void demoReaderVsStream() throws IOException {
        System.out.println("\n===== 6. Bytes vs characters =====");
        String hindi = "\u0928\u092E\u0938\u094D\u0924\u0947";      // the Hindi word "namaste"
        byte[] bytes = hindi.getBytes(StandardCharsets.UTF_8);
        System.out.println("Characters in the word : " + hindi.length());
        System.out.println("Bytes in UTF-8         : " + bytes.length);

        int byteCount = 0;
        try (InputStream is = new ByteArrayInputStream(bytes)) {
            while (is.read() != -1) byteCount++;
        }
        int charCount = 0;
        try (InputStreamReader r = new InputStreamReader(
                new ByteArrayInputStream(bytes), StandardCharsets.UTF_8)) {
            while (r.read() != -1) charCount++;
        }
        System.out.println("InputStream.read() loop ran " + byteCount + " times (bytes)");
        System.out.println("Reader.read() loop ran       " + charCount + " times (characters)");
    }

    // ========================================================
    // BufferedReader
    // ========================================================
    // WHY BUFFER?  Every read from keyboard/file/network is SLOW.
    // A buffer reads a big block (BufferedReader: 8192 chars) in ONE go
    // and then hands you small pieces from memory. Fewer slow trips = faster.
    //
    // Good : readLine() gives a full line as String, fast for big input.
    // LIMITS of BufferedReader:
    //   1. Only gives Strings (readLine) or single chars (read).
    //      No nextInt(), nextDouble(): you parse yourself (Integer.parseInt).
    //   2. Splitting a line into many numbers is manual (split(" ")).
    //   3. Throws a CHECKED exception (IOException): you must handle it.
    //   4. Long to type (two wrappers).
    // ========================================================
    static void demoBufferedReader() throws IOException {
        System.out.println("\n===== 7 and 8. BufferedReader =====");
        String fakeInput = "Abhay\n25\n10 20 30\n";
        BufferedReader br = new BufferedReader(
                new InputStreamReader(new ByteArrayInputStream(fakeInput.getBytes())));

        String name = br.readLine();                         // a line as String
        int age = Integer.parseInt(br.readLine());           // manual conversion
        String[] parts = br.readLine().split(" ");           // manual splitting
        int sum = 0;
        for (String p : parts) sum += Integer.parseInt(p);
        System.out.println("name = " + name + ", age = " + age + ", sum of numbers = " + sum);
        System.out.println("next readLine() at the end gives: " + br.readLine());   // null = end
    }

    // ========================================================
    // 8. WHY Scanner EXISTS
    // ========================================================
    // Scanner (java.util) does the parsing for you:
    //   nextInt(), nextDouble(), nextLine(), next(), hasNext()...
    // It can split input by spaces (default) or by any pattern.
    // No IOException to handle. Easy for beginners.
    //
    // Downside: slower (it uses regular expressions inside, 1024-char buffer),
    // noticeable when reading lakhs of numbers.
    //
    // FAMOUS TRAP: nextInt() reads only the number and leaves the Enter (\n)
    // in the buffer. The next nextLine() then reads that leftover and
    // returns an EMPTY string.
    // ========================================================
    static void demoScanner() {
        System.out.println("\n===== 8 and 9. Scanner =====");
        Scanner sc = new Scanner("Abhay 25 98.5\n");         // Scanner can read a String too
        String name = sc.next();
        int age = sc.nextInt();
        double marks = sc.nextDouble();
        System.out.println("name = " + name + ", age = " + age + ", marks = " + marks);

        System.out.println("--- nextInt() then nextLine() trap ---");
        Scanner sc2 = new Scanner("10\nAbhay Tripathi\n");
        int number = sc2.nextInt();
        String wrong = sc2.nextLine();                       // reads leftover "\n" only
        System.out.println("number = " + number + ", wrong nextLine() = [" + wrong + "]");
        String right = sc2.nextLine();                       // the real next line
        System.out.println("real next line = [" + right + "]");
        // FIX: call nextLine() once after nextInt() to eat the leftover Enter,
        // or read everything with nextLine() and convert with Integer.parseInt().
    }

    // ========================================================
    // THE 3 INTERACTIVE VERSIONS (each needs you to type)
    // Use ONLY ONE of them per run. Never mix Scanner, BufferedReader and
    // System.in.read() on the same System.in: each one reads AHEAD into its
    // own buffer, so the others lose data.
    // ========================================================

    // (a) Scanner: your original code
    static void interactiveScanner() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name (Scanner): ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name);
        // sc.close() would also CLOSE System.in; skip it for System.in in small programs.
    }

    // (b) BufferedReader
    static void interactiveBufferedReader() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter your name (BufferedReader): ");
        String name = br.readLine();
        System.out.println("Hello, " + name);
    }

    // (c) System.in.read(): ONE byte only
    static void interactiveSystemInRead() throws IOException {
        System.out.print("Type one letter and press Enter: ");
        int b = System.in.read();
        System.out.println("Byte value = " + b + ", character = " + (char) b);
    }

    // ========================================================
    // MAIN
    // ========================================================
    public static void main(String[] args) throws IOException {
        demoSystemOutAndErr();
        demoByteStreams();
        demoSystemInRead();
        demoReaderVsStream();
        demoBufferedReader();
        demoScanner();

        System.out.println("\n===== REAL INPUT (type something) =====");
        interactiveScanner();
        // interactiveBufferedReader();    // try this instead: comment the line above first
        // interactiveSystemInRead();      // or this one
    }
}

/*
 * ============================================================
 *  9. Scanner vs BufferedReader
 * ============================================================
 *  Feature              Scanner                   BufferedReader
 *  -------------------  ------------------------  ---------------------------
 *  Package              java.util                 java.io
 *  Reads                int, double, String...    String (line) or char only
 *  Parsing              built in (nextInt...)     manual (Integer.parseInt)
 *  Speed                slower                    faster (big input)
 *  Buffer size          1024 chars                8192 chars
 *  Exception            none to handle            IOException (checked)
 *  Easy for beginner    YES                       a bit longer to write
 *  Use when             small programs, learning  large input, performance
 *                       (menus, small tests)      (coding contests, big files)
 *
 *  WHICH ONE?  Learning and small programs: Scanner.
 *              Lots of input / speed matters: BufferedReader.
 *
 * ============================================================
 *  SUMMARY
 * ============================================================
 *  System          : class with static in, out, err.
 *  System.out      : PrintStream (screen).  System.err: PrintStream (errors).
 *  System.in       : InputStream (keyboard, bytes only).
 *  Stream          : flow of data from a source to a destination.
 *  InputStream / OutputStream : abstract parents of all BYTE streams.
 *  Reader / Writer : parents of CHARACTER streams (for text).
 *  read()          : returns one byte (0-255) or -1 at the end.
 *  InputStreamReader : bytes -> characters.
 *  BufferedReader  : buffer + readLine(), faster.
 *  Scanner         : easy parsing of numbers and words.
 *
 * ============================================================
 *  INTERVIEW Q&A (SDE ROLE)
 * ============================================================
 *  Q1. How does System.out.println() work?
 *  A1. System is a class, out is its static PrintStream variable, println is a
 *      method of PrintStream. Output goes to the standard output stream (console).
 *
 *  Q2. Difference between System.out and System.err?
 *  A2. Both are PrintStreams to the console, but they are separate channels.
 *      err is for errors and can be redirected separately from out.
 *
 *  Q3. Why are InputStream and OutputStream abstract?
 *  A3. Different sources (file, memory, network) read in different ways. The
 *      abstract class defines the common contract (read/write) and each child
 *      supplies the real implementation.
 *
 *  Q4. Byte stream vs character stream?
 *  A4. Byte streams handle raw bytes (any data). Character streams handle text and
 *      apply a charset (like UTF-8) to turn bytes into characters.
 *
 *  Q5. What does System.in.read() return?
 *  A5. One byte as an int (0-255), or -1 when input ends.
 *
 *  Q6. What does InputStreamReader do?
 *  A6. Converts a byte stream into a character stream using a charset.
 *
 *  Q7. Why is BufferedReader faster?
 *  A7. It reads a large block into memory once and serves small reads from memory,
 *      so there are fewer slow calls to the source.
 *
 *  Q8. Limitations of BufferedReader?
 *  A8. Returns only String/char, no direct int/double reading, manual parsing,
 *      and handles a checked IOException.
 *
 *  Q9. Why does nextLine() return an empty string after nextInt()?
 *  A9. nextInt() leaves the newline in the buffer; nextLine() reads that leftover.
 *
 *  Q10. Is it safe to close System.in?
 *  A10. Closing a Scanner or reader wrapped around System.in closes System.in itself,
 *       and you cannot reopen it in that run. For small programs avoid closing it.
 *
 *  Q11. What is the decorator (wrapper) idea in Java I/O?
 *  A11. Streams wrap other streams to add features:
 *       new DataInputStream(new BufferedInputStream(new FileInputStream(f))).
 *
 *  Q12. Why must we close streams, and how?
 *  A12. Open streams hold OS resources (file handles). Use try-with-resources so
 *       they close automatically.
 *
 *  Q13. What does the -1 return value mean?
 *  A13. End of stream (no more data). Also the loop stopper:  while ((b = in.read()) != -1)
 *
 *  Q14. How do you read a whole file's bytes quickly?
 *  A14. new FileInputStream(f).readAllBytes()  or  Files.readAllBytes(path).
 *
 *  PRACTICE:
 *   1. Use Scanner to read your name, age and marks and print them in one line.
 *   2. Use BufferedReader to read n and then n numbers (space separated) and print the sum.
 *   3. Reproduce the nextInt()/nextLine() trap with real keyboard input, then fix it.
 *   4. Write a program that writes 3 lines into a file using FileOutputStream and
 *      reads them back with FileInputStream.
 *   5. Use System.setErr() to send error output into a ByteArrayOutputStream.
 * ============================================================
 */