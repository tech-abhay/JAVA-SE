// ================= JAVA GENERICS =================
// File ka naam : GenericsNotes.java
// Generics --> type ko parameter bana do, ek code har type ke liye

public class lec27GenericsNotes {
    public static void main(String[] args) {
        Demo.main(args);
        Demo2.main(args);
        Demo3.main(args);
        Demo4.main(args);
        Demo5.main(args);
        Demo6.main(args);
        Demo7.main(args);
    }
}

// ---------- 1. Upcasting and Downcasting ----------

class Demo {
    public static void main(String[] args) {
        // Upcasting --> child to parent (automatic)
        String s = "Hello";
        Object obj = s;
        System.out.println(obj);

        // Downcasting --> parent to child (manual)
        Object obj2 = "Aditya";
        String s2 = (String) obj2;
        System.out.println(s2);

        Object obj3 = 10;       // andar Integer hai
        try {
            String s3 = (String) obj3;   // compile ho jata hai, run time par fail
            System.out.println(s3);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException");
        }
    }
}

// ---------- 2. Object wala Box (problem) ----------
// Object --> Too generic (Type information is lost)

class Demo2 {
    public static void main(String[] args) {
        ObjectBox b1 = new ObjectBox(10);
        ObjectBox b2 = new ObjectBox("Hello");
        ObjectBox b3 = new ObjectBox(true);

        // Downcasting har baar karna padta hai
        Integer x = (Integer) b1.getValue();
        String s = (String) b2.getValue();
        Boolean b = (Boolean) b3.getValue();

        System.out.println(x + 5);    // 15
        System.out.println(s + 5);    // Hello5
        System.out.println(b);        // true

        // String s1 = (String) b1.getValue();   // ClassCastException
    }
}

class ObjectBox {
    private Object value;

    ObjectBox(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return this.value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}

// ---------- 3. Generics ----------
// Type information is not lost, galti compile time par pakdi jati hai

class Demo3 {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(10);        // Type argument
        Box<String> b2 = new Box<>("Hello");
        Box<Boolean> b3 = new Box<>(false);

        System.out.println(b1.getValue() + 5);  // 15, casting nahi chahiye
        System.out.println(b2.getValue());
        System.out.println(b3.getValue());

        // String s = (String) b1.getValue();   // compile error
        // Box<int> b4;                          // primitive allowed nahi
    }
}

class Box<T> {      // type parameter
    private T value;

    Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return this.value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

// ---------- 4. Generic class with 2 types ----------

class Demo4 {
    public static void main(String[] args) {
        Pair<Integer, String> p1 = new Pair<>(23, "Aditya");

        System.out.println(p1.first + " , " + p1.second);
    }
}

class Pair<T, U> {
    T first;
    U second;

    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
}

// ---------- 5. Generic Methods ----------
// <T> returnType methodName(T parameter) { }

class Demo5 {
    public static void main(String[] args) {
        Integer y = getResult(23);    // Type inference --> Java khud T samajh leta hai
        System.out.println(y);

        printPair(11, 23);
    }

    public static <T> T getResult(T x) {    // <T> Type parameter
        return x;
    }

    public static <T, U> void printPair(T first, U second) {
        System.out.println(first + " , " + second);
    }
}

// ---------- 6. Bounds in Generics ----------
// Upper bound --> T is Number or its subtype

class Demo6 {
    public static void main(String[] args) {
        NumberBox<Integer> b1 = new NumberBox<>();
        b1.value = 5;
        b1.printDouble();       // 5.0

        // NumberBox<String> b2;   // compile error
    }
}

class NumberBox<T extends Number> {
    T value;

    public void printDouble() {
        System.out.println(value.doubleValue());
    }
}

// ---------- 7. Multiple bounds ----------
// class pehle, phir interface : <T extends Class & Interface>

class Demo7 {
    public static void main(String[] args) {
        SwimBox<Fish> b1 = new SwimBox<>();
        b1.value = new Fish();
        b1.value.swim();
        b1.value.display();

        // SwimBox<Dog> b2;     // error, Dog Swimmable nahi hai
    }
}

class SwimBox<T extends Animal & Swimmable> {
    T value;
}

class Animal {
    void display() {
        System.out.println("Displaying Animal");
    }
}

interface Swimmable {
    void swim();
}

class Dog extends Animal {
}

class Fish extends Animal implements Swimmable {
    @Override
    public void swim() {
        System.out.println("Fish is swimming");
    }
}

/*
---------- Short summary ----------
- Type safety : galat type compile time par hi pakda jata hai
- Casting ki zarurat nahi
- Code reuse : ek class, bahut types
- Type Erasure : compile ke baad T hat jata hai (bound na ho to Object ban jata hai)
*/