// ================= JAVA ENUM NOTES =================
// File ka naam : EnumNotes.java
// Run karne par saare demo ek ke baad ek chalenge

public class lec23EnumNotes {
    public static void main(String[] args) {
        Demo.main(args);
        Demo2.main(args);
        Demo3.main(args);
        Demo4.main(args);
        Demo5.main(args);
        Demo6.main(args);
    }
}

// ---------- 1. int/String constants ki problem ----------

// Enum --> fixed constants ka set
// Pehle dekhte hain int/String constants ki problem

class Demo {
    public static void main(String[] args) {
        // int status = PaymentStatusString.SUCCESS;   // String, int me nahi aayega
        // System.out.println(status);

        // int status2 = 100;                    // koi bhi number de sakte hain
        // if(status == Role.ADMIN) {            // payment ko role se compare, galat
        // }

        String status = PaymentStatusString.SUCCESS;
        System.out.println(status);              // Success

        if(status == "success") {                // false, value "Success" hai (equals() use karo)
        }
    }
}

// payment status --> success, failed, pending
// final --> value change nahi hogi

/*
Problems with this approach :
1. Type safety
2. Poor Readability
3. No Grouping of related entities
*/

class PaymentStatusString {
    public static final String SUCCESS = "Success";
    public static final String FAILED = "Failed";
    public static final String PENDING = "Pending";
}

class Role {
    public static final int USER = 1;
    public static final int ADMIN = 2;
    public static final int MANAGER = 2;        // same value, error nahi aata
}

// ---------- 2. Enum se type safety ----------

// Enum --> Enumerations (Enumerated type)
// Enum --> Predefined set of constants

class Demo2 {
    public static void main(String[] args) {
        // int status = PaymentStatus2.SUCCESS;         // purana tarika

        PaymentStatus status = PaymentStatus.FAILED;    // type safety, sirf 3 values

        System.out.println(status.name());              // FAILED
    }
}

enum PaymentStatus {
    SUCCESS,
    FAILED,
    PENDING;
}

class PaymentStatus2 {
    public static final int SUCCESS = 1;
    public static final int FAILED = 2;
    public static final int PENDING = 3;
}

// ---------- 3. Enum constructor ----------

// Enum me field, constructor aur method bhi ho sakte hain

class Demo3 {
    public static void main(String[] args) {
        DirectionDegree d = DirectionDegree.SOUTH;

        System.out.println(d.getDegree());      // 180
    }
}

enum DirectionDegree {
    NORTH(0),       // constructor call
    SOUTH(180),
    EAST(90),
    WEST(270);

    private int degree;

    DirectionDegree(int degree) {     // enum constructor private hi hota hai
        this.degree = degree;
    }

    public int getDegree() {
        return this.degree;
    }
}

// ---------- 4. Har constant ka apna method ----------

// Har constant ka apna method ho sakta hai

class Demo4 {
    public static void main(String[] args) {
        DirectionMove d = DirectionMove.NORTH;

        d.move();       // Move up (Y + 1)
    }
}

enum DirectionMove {
    NORTH {
        @Override
        public void move() {
            System.out.println("Move up (Y + 1)");
        }
    },
    SOUTH {
        @Override
        public void move() {
            System.out.println("Move down (Y - 1)");
        }
    },
    EAST {
        @Override
        public void move() {
            System.out.println("Move right (X + 1)");
        }
    },
    WEST {
        @Override
        public void move() {
            System.out.println("Move left (X - 1)");
        }
    };

    public abstract void move();    // sabko implement karna padega
}

// ---------- 5. Enum methods ----------

// values()   --> saare constants ka array, loop chala sakte hain
// valueOf()  --> String ko enum constant banata hai (galat naam = IllegalArgumentException)
// name()     --> exact naam, override nahi hota
// toString() --> by default naam, override kar sakte hain
// ordinal()  --> position, 0 se start
// equals(), hashCode() --> pehle se bane hain, == bhi safe hai

class Demo5 {
    public static void main(String[] args) {
        Direction[] directions = Direction.values();

        for(Direction d : directions) {
            System.out.println(d.name());
        }

        Direction d = Direction.valueOf("EAST");
        System.out.println(d);              // EAST

        System.out.println(d.ordinal());    // 2
    }
}

enum Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    // @Override
    // public String toString() {
    //     return this.name() + " Direction";
    // }
}

// ---------- 6. Switch case, use cases, internal working ----------

// Enum with switch case

class Demo6 {
    public static void main(String[] args) {
        PaymentStatus status = PaymentStatus.PENDING;

        switch(status) {
            case SUCCESS:       // sirf constant ka naam
                System.out.println("Payment ho gaya");
                break;
            case FAILED:
                System.out.println("Payment fail hua");
                break;
            case PENDING:
                System.out.println("Wait karo");
                break;
        }
    }
}

/*
Real-world use cases : order status, user role, payment mode, days

Internal working :
- compiler enum ko class banata hai jo java.lang.Enum extend karti hai
- har constant ek public static final object hota hai
- new se object nahi bana sakte

Enum vs constants :
- fixed set of values --> enum
- ek single value (MAX_LIMIT = 100) --> static final
*/