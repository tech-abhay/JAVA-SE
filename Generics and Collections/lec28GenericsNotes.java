import java.util.ArrayList;
import java.util.List;

/*
 * =====================================================================
 *  GENERICS NOTES (Saare 5 lectures ek hi file mein)
 * =====================================================================
 *
 *  FILE KAISE CHALAYEIN (VS Code):
 *    - File ka naam GenericsNotes.java hi rehna chahiye
 *    - Run dabao, saare 5 demos ek ke baad ek chalenge
 *    - Kisi ek demo ko alag chalana ho to main() mein baaki ki lines comment kar do
 *
 *  YE FILE EK HI KYU CHAL RAHI HAI?
 *    Ek file mein sirf EK "public class" ho sakti hai.
 *    Isliye Demo, Demo2... ko public class ki jagah METHODS bana diya
 *    (demo1(), demo2() ...), aur Animal / Dog / Cat / Labrador sab demos
 *    ke liye common hain (sirf ek baar likhe hain).
 *
 *  INDEX:
 *    demo1()  -> Array (covariant) vs Generics (invariant)
 *    demo2()  -> List<?>               (unbounded wildcard)
 *    demo3()  -> List<? extends X>     (upper bound, PRODUCER)
 *    demo4()  -> List<? super X>       (lower bound, CONSUMER)
 *    demo5()  -> <T> vs <?>            (type parameter vs wildcard)
 * =====================================================================
 */
public class lec28GenericsNotes {

    public static void main(String[] args) {
        demo1();
        demo2();
        demo3();
        demo4();
        demo5();

        /*
         * POORA EXPECTED OUTPUT:
         *
         *   ===== DEMO 1 =====
         *   ArrayStoreException aayi: java.lang.ArrayStoreException: Animal
         *   Dog Eating
         *   Dog Eating
         *   Dog Eating
         *   Dog Eating
         *   ===== DEMO 2 =====
         *   Dog
         *   ===== DEMO 3 =====
         *   Dog Eating
         *   Dog Eating
         *   ===== DEMO 4 =====
         *   Animal Eating
         *   Animal Eating
         *   Animal Eating
         *   Dog Eating
         *   Animal Eating
         *   Dog Eating
         *   ===== DEMO 5 =====
         *   Hello
         */
    }

    // =================================================================
    //  LECTURE 1: Array vs Generics  (Covariant vs Invariant)
    // =================================================================
    /*
     *  PEHLE BASIC SAMAJH LO (Inheritance):
     *    - Dog, Animal ka child hai (Dog extends Animal).
     *    - To "Animal animal = new Dog();" ALLOWED hai. (Isse Upcasting kehte hain)
     *      Matlab: Parent ke reference mein Child ka object rakh sakte ho.
     *    - Lekin ULTA nahi hota: Dog d = new Animal(); -> ERROR
     *
     *  AB ASLI TOPIC:
     *    1) ARRAY  -> COVARIANT hota hai
     *         Dog[] ko Animal[] mein daal sakte ho (compile hoga).
     *         PROBLEM: compile ho jata hai, par RUNTIME pe error aa sakta hai.
     *
     *    2) GENERICS (List<Dog>) -> INVARIANT hota hai
     *         List<Dog> ko List<Animal> mein NAHI daal sakte (compile error).
     *         Dog aur Animal ka relation hai, par List<Dog> aur List<Animal>
     *         ka koi relation nahi hai. Dono bilkul alag type hain.
     *
     *  KYU Generics ko invariant rakha gaya?  (Safety ke liye)
     *    Agar List<Dog> ko List<Animal> maan lete, to us list mein koi Cat bhi
     *    daal sakta tha, aur list "sirf Dogs ki" thi -> type safety toot jati.
     *    Isliye Java compile time pe hi rok deta hai.
     *
     *  YAAD RAKHNE WALI LINE:
     *    Array   = Covariant (compile OK, runtime pe risk)
     *    List<T> = Invariant (compile time pe hi safe)
     */
    static void demo1() {
        System.out.println("===== DEMO 1 =====");

        // Invariant in generics
        //Animal animal = new Dog();   // Upcasting: ye chalega (Parent ref = Child object)
        // animal.eat();               // Animal ka method, chalega
        // animal.walk();              // Animal ka method, chalega
        // animal.bark();              // ERROR! reference Animal ka hai, isliye sirf Animal ke methods dikhenge

        // List<Dog> dogs = new ArrayList<>();
        // List<Animal> animals = dogs;   // COMPILE ERROR! Generics invariant hain.

        // ----------- Ab ARRAY ka example (covariant) -----------

        Dog[] dogs = new Dog[10];   // Asli object: Dog ka array (10 jagah)
        Animal[] animals = dogs;    // OK! Array covariant hai. animals aur dogs SAME array ko point kar rahe hain.

        animals[0] = new Dog();     // OK (andar Dog hi daal rahe hain)
        animals[1] = new Dog();
        animals[2] = new Dog();
        animals[3] = new Dog();

        // YAHAN PROBLEM:
        // Compiler ko lagta hai animals "Animal[]" hai, to Animal daalna theek hai (compile OK).
        // Par ASLI array "Dog[]" hai, Dog[] mein Animal nahi ja sakta.
        // Isliye RUNTIME pe ye line "ArrayStoreException" throw karti hai.
        //
        // NOTE: Original code mein try-catch nahi tha, to program yahin crash ho jata.
        // Yahan maine try-catch laga diya hai taaki baaki demos bhi chal sakein.
        try {
            animals[4] = new Animal();   // <-- RUNTIME ERROR: ArrayStoreException
        } catch (ArrayStoreException e) {
            System.out.println("ArrayStoreException aayi: " + e);
        }

        for (Animal animal : animals) {

            if (animal == null) {   // baaki 6 jagah null hain (kuch daala hi nahi), unhe skip karo
                continue;
            }

            animal.eat();   // Dog ne eat() override kiya hai, isliye "Dog Eating" aayega
        }

        /*
         * SEEKH: Isi wajah se Generics ko invariant banaya gaya,
         *        taaki aisi galti compile time pe hi pakdi jaye, runtime pe nahi.
         */
    }

    // =================================================================
    //  LECTURE 2: Wildcard  <?>   (Unbounded Wildcard)
    // =================================================================
    /*
     *  PROBLEM (pichle lecture se):
     *    List<Dog> ko List<Animal> wale method mein nahi bhej sakte (invariant).
     *    To agar ek hi method banana hai jo KISI BHI type ki list le sake?
     *
     *  SOLUTION: Wildcard  <?>
     *    "?" ka matlab: "koi bhi type, mujhe farak nahi padta / pata nahi kaunsa hai"
     *    List<?> matlab: kisi bhi type ki list (List<Dog>, List<Animal>, List<String>... sab chalegi)
     *
     *  List<?> ke RULES:
     *    READ  (get) -> kar sakte ho, lekin milega sirf "Object" type ka.
     *                   (kyunki Java ko pata nahi andar actual type kya hai)
     *    WRITE (add) -> NAHI kar sakte (sirf null add ho sakta hai).
     *                   (kyunki List<Dog> mein Cat daal diya to? Safety!)
     *
     *  Kab use karein?  Jab sirf padhna hai aur type se matlab nahi.
     */
    static void demo2() {
        System.out.println("===== DEMO 2 =====");

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());

        fun2(dogs);   // List<Dog> bhej di, chal jayegi kyunki fun2 List<?> leta hai

        // List<Animal> animals = new ArrayList<>();
        // animals.add(new Animal());
        // animals.add(new Animal());

        // fun2(animals);   // Ye bhi chalega kyunki fun2(List<?>) hai
    }

    // Ye wala method sirf List<Animal> leta tha, isliye List<Dog> nahi le sakta tha (invariant)
    // static void fun(List<Animal> animals) {
    //     for(Animal animal : animals) {
    //         animal.eat();
    //     }
    // }

    // Ye wala method KISI BHI type ki list leta hai
    // (Naam fun2 isliye rakha kyunki ek hi class mein fun, fun3, fun4 ka naam
    //  same hota to overload conflict aata.)
    static void fun2(List<?> values) {

        // Padhne pe har element "Object" ki tarah milta hai
        // for(Object obj : values) {
        //     System.out.println(obj.getClass().getName());
        // }

        //values.add(new Dog()); // WRONG! List<?> mein add nahi kar sakte (compile error)

        Object obj = values.get(0);           // READ ho gaya, par type "Object" mila
        Animal a = (Animal) obj;              // Animal method chahiye to manually cast karna padega
        System.out.println(obj.getClass().getName());   // Asli class ka naam print karega: Dog

        /*
         * SEEKH:
         *   - List<?>  = kuch bhi chalega, par sirf Object ki tarah padh sakte ho
         *   - add nahi kar sakte
         *   - Cast karna padta hai, jo risky ho sakta hai (isliye aage bounded wildcards aate hain)
         */
    }

    // =================================================================
    //  LECTURE 3: Upper Bounded Wildcard   <? extends Animal>
    // =================================================================
    /*
     *  PROBLEM with List<?>:
     *    Cast karna padta tha, aur koi bhi type (even Integer) chal jata tha.
     *    Chahiye: "sirf Animal ya uske children (Dog, Cat...) ki list"
     *
     *  SOLUTION:  List<? extends Animal>
     *    Matlab: "Animal ya Animal ka koi bhi child (Dog, Cat, Labrador...)"
     *    Yani Animal = UPPER LIMIT (isse upar ka type nahi chalega)
     *
     *  Kya accept hoga?
     *      List<Animal>   -> YES
     *      List<Dog>      -> YES
     *      List<Cat>      -> YES
     *      List<Integer>  -> NO (Integer Animal ka child nahi hai)
     *
     *  RULES:
     *    READ  (get) -> KAR SAKTE HO, aur milega "Animal" type ka (cast nahi chahiye!)
     *    WRITE (add) -> NAHI kar sakte (sirf null)
     *
     *  WRITE kyu nahi?
     *    Maan lo list asal mein List<Dog> hai, aur tum Cat add kar do -> galat!
     *    Java ko pata nahi list kis child type ki hai, isliye add band hai.
     *
     *  Yaad rakhne ka tarika:  PRODUCER EXTENDS
     *    Jo list tumhe data DETI hai (tum sirf padhte ho) -> extends use karo.
     */
    static void demo3() {
        System.out.println("===== DEMO 3 =====");

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());

        // List<Animal> animals = new ArrayList<>();
        // animals.add(new Animal());
        // animals.add(new Animal());

        // List<Integer> l = new ArrayList<>();
        // fun3(l);   // ERROR! Integer, Animal ka child nahi hai

        fun3(dogs);   // OK, Dog extends Animal
    }

    static void fun3(List<? extends Animal> values) {
        // READ: seedha Animal milta hai, cast ki zarurat nahi
        // (Original code mein ye loop comment tha. Yahan uncomment kiya hai
        //  taaki output dikhe aur samajh aaye.)
        for (Animal a : values) {
            a.eat();   // Dog ne eat() override kiya hai, to "Dog Eating" (POLYMORPHISM)
        }

        //values.add(new Dog());   // ERROR! extends wali list mein add nahi hota
    }

    // =================================================================
    //  LECTURE 4: Lower Bounded Wildcard   <? super Animal>
    // =================================================================
    /*
     *  Pichle lecture mein extends ke saath WRITE nahi kar sakte the.
     *  Agar list mein ADD karna hai, to SUPER use karo.
     *
     *  List<? super Animal>
     *    Matlab: "Animal ya Animal ka PARENT (Animal, Object)"
     *    Yani Animal = LOWER LIMIT
     *
     *  Kya accept hoga?
     *      List<Animal>  -> YES
     *      List<Object>  -> YES
     *      List<Dog>     -> NO (Dog, Animal ka child hai, parent nahi)
     *
     *  RULES:
     *    WRITE (add) -> KAR SAKTE HO: Animal aur uske saare children (Dog, Cat, Labrador)
     *                   Kyu? Kyunki list kam se kam Animal ki hai, to Animal ya uska
     *                   koi bhi child usme safely ja sakta hai.
     *    READ  (get) -> milega sirf "Object" (cast karna padega)
     *                   Kyu? Kyunki list List<Object> bhi ho sakti hai, to andar kuch bhi ho sakta hai.
     *
     *  Yaad rakhne ka tarika:  CONSUMER SUPER
     *    Jo list data LETI hai (tum usme daalte ho) -> super use karo.
     *
     *  PECS = Producer Extends, Consumer Super  (interview mein poocha jata hai!)
     */
    static void demo4() {
        System.out.println("===== DEMO 4 =====");

        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal());
        animals.add(new Animal());

        fun4(animals);
    }

    public static void fun4(List<? super Animal> values) {
        // writing  (super mein add allowed hai)
        values.add(new Animal());
        values.add(new Dog());        // Dog is-a Animal, OK
        values.add(new Cat());        // Cat is-a Animal, OK
        values.add(new Labrador());   // Labrador is-a Dog is-a Animal, OK

        // Reading  (type Object milta hai, isliye cast zaroori)
        for (Object obj : values) {
            Animal a = (Animal) obj;
            a.eat();
        }

        /*
         * OUTPUT:
         *   Animal Eating   (pehle se 2 Animal the + 1 naya Animal = 3 baar)
         *   Animal Eating
         *   Animal Eating
         *   Dog Eating      (Dog)
         *   Animal Eating   (Cat ne eat() override nahi kiya, to Animal wala chalega)
         *   Dog Eating      (Labrador ne Dog se eat() inherit kiya)
         */
    }

    // =================================================================
    //  LECTURE 5: Type Parameter <T>   vs   Wildcard <?>
    // =================================================================
    /*
     *  <T> = TYPE PARAMETER (ek naam/variable jaisa, type ke liye)
     *    - Tum khud declare karte ho (class ya method ke saath).
     *    - T ek asli type ka placeholder hai, jo baad mein decide hota hai.
     *    - T ko code ke andar use kar sakte ho (T a, T value, return T...).
     *
     *  <?> = WILDCARD (anjaan type)
     *    - Declare nahi karna padta, sirf USE hota hai (List<?>, List<? extends X>).
     *    - Naam nahi hota, isliye andar use nahi kar sakte.
     *
     *  FARAK ek line mein:
     *    <T> = "mujhe type ka naam chahiye taaki baar-baar use kar sakun"
     *    <?> = "mujhe type se matlab nahi, bas koi bhi chalega"
     *
     *  EXAMPLE: fun5(T a, T b)
     *    Dono parameters SAME type ke hone chahiye (dono String ya dono Integer).
     *    Ye relation <?> se nahi ban sakta. Isliye jahan type ko link karna ho wahan <T>.
     *
     *  Do jagah <T> lagta hai:
     *    1) Generic CLASS   ->  class Box<T> { T value; }   (neeche dekho)
     *    2) Generic METHOD  ->  public static <T> void fun5(T a, T b)
     *       (Method mein <T> return type se PEHLE likhte hain)
     */
    static void demo5() {
        System.out.println("===== DEMO 5 =====");

        Box<String> b1 = new Box<>();   // T ki jagah String aa gaya, ab value ek String hogi
        b1.value = "Hello";
        System.out.println(b1.value);   // Output: Hello

        fun5(10, 20);                   // T = Integer
        fun5("a", "b");                 // T = String
        // fun5(10, "b");               // Dono alag type, T ko ek common type (Object jaisa) banana padega, isliye dhyan rakho
    }

    public static <T> void fun5(T a, T b) { // type parameter

    }

    /*
     * =====================================================================
     *  POORE CHAPTER KA SUMMARY  (Revision ke liye)
     * =====================================================================
     *
     *  | Syntax               | Matlab                      | Read   | Write (add)  |
     *  |----------------------|-----------------------------|--------|--------------|
     *  | List<Dog>            | Sirf Dog (invariant)        | Dog    | Dog          |
     *  | List<?>              | Koi bhi type                | Object | NAHI         |
     *  | List<? extends X>    | X ya X ke children (upper)  | X      | NAHI         |
     *  | List<? super X>      | X ya X ke parents (lower)   | Object | X + children |
     *
     *  <T> vs <?> :
     *    <T> = type ka naam banana (declare), baad mein use kar sakte hain
     *    <?> = anjaan type, sirf pass karte waqt use hota hai
     *
     *  super and extends :
     *    extends -> sirf PADHNA hai (Producer)       -> PE
     *    super   -> sirf LIKHNA (add) hai (Consumer) -> CS
     *    PECS = Producer Extends, Consumer Super
     *
     *  Array vs Generics:
     *    Array    -> Covariant (Dog[] = Animal[] chalega, runtime error ka risk)
     *    Generics -> Invariant (List<Dog> != List<Animal>, compile time safety)
     * =====================================================================
     */
}

// ---------------------------------------------------------------------
//  Common classes (saare demos inhi ko use karte hain)
// ---------------------------------------------------------------------

class Animal {
    void eat() {
        System.out.println("Animal Eating");
    }

    void walk() {
        System.out.println("Walking");
    }
}

class Dog extends Animal {
    @Override                      // Parent ke eat() ko apne tarike se likh diya (Overriding)
    void eat() {
        System.out.println("Dog Eating");
    }

    void bark() {
        System.out.println("Barking");
    }
}

class Labrador extends Dog {

}

class Cat extends Animal {

}

// Lecture 5 ke liye: Generic class. T = placeholder, Box<String> banate hi T = String
class Box<T> {
    T value;
}