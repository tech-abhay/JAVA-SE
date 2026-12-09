public class lec19NestedClasses {
    public static void main(String[] args) {
        // Outer outer = new Outer();
        // Outer.Inner inner = new Outer.Inner(outer);
        // inner.fun();
        // Outer outer = new Outer();
        // Outer.Inner inner = new Outer.Inner(); that is wrong
        // Outer.Inner inner = outer.new Inner();
        // inner.fun();/// java 16 after we can use static method in inner class 
        // Outer outer = new Outer();
        // outer.greet();
        // Person p1 = new Person();
        // p1.introduce();
        // Person p2 = new Guest();
        // p2.introduce(); 
        Person p2 = new Person(){
            @Override
            void introduce(){
                System.out.println("Hi , I'm a Guest!");
            }
        };
        p2.introduce();
        //method variable vcan be inside it 
        // constructor can not be into it 
    }
}
//Anonymous class 
class Person{
    void introduce(){
        System.out.println("HI , I am a Person");
    }
}
// class Guest extends Person{
//     @Override
//     void introduce(){
//         System.out.println("Hi I am a Guest!");
//     }
// }
// //local classes 
// class Outer{
//     void greet(){
//         class Local{
//             void sayHello(){
//                 System.out.println("Hello");
//             }
//         }
//         Local local = new Local();
//         local.sayHello();
//     }
// }
//inner class
// class Outer{
//     class Inner{
//         void fun(){
//             System.out.println("Hello");
//         }
//     }
// }

//Static nested classes 
// class Outer{

//     static int x=4;
//     int y = 4;

//     static class Inner{
//         Outer outer;
//         String name;
//         Static int number;
//         Inner(Outer outer){
//             this.outer = outer;
//         }
//         void fun(){
//             System.out.println(x);
//             System.out.println(outer.y);//error
//         }
//     }
// }
// class BankAccount{

//     private static class InterestCalculator{
//         static double calculateYearly(double principal , double rate){
//             return principal * rate;
//         }
//     }
//     public double computeInterest(double principal){
//         return  InterestCalculator.calculateYearly(principal , 0.09);
//     }
// }
// Use cases of static nested classes 
/*
1- A helper class for any class.
builder design pattern 
request response 
*/
// Topics Covered
// • Types of Nested Classes in Java
// • Why classes are nested
// • Static Nested Classes
// • Real world use cases of static nested classes
// • Inner Classes and object relationships
// • Memory representation of inner class objects
// • Why static members were restricted in inner classes in older Java
// • Local Classes inside methods
// • Effective Final rule explained
// • Anonymous Classes and practical examples
// • When each nested class type is used in real systems 
// hierarch of static inner Anonymous local 