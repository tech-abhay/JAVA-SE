import java.time.chrono.AbstractChronology;

public class lec15StaticnFinal {
      class Student{
        String name;
        int age;
        int rollNumber;
        static String college;

        Student(String name , int age , int rollNumber , String college){
            this.name = name;
            this.age = age;
            this.rollNumber = rollNumber;
        }
    }
    public static void main(String[] args) {
       // Static keyword
       Student.college = "RGPV BHOPAL";
        Student s1 = new Student("Abhay", 022, 127, Student.college)
    }
}
// obj variable 
// class variable \
// instnance variable
//   What You Will Learn :
// What the static keyword means in Java
// How static variables and static methods work
// Important rules of static members
// What a static block is and when it executes
// How the final keyword works in Java
// Why the main() method must be static
// What static final variables represent
// Understanding the String[] args parameter