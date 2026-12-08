public class lec17Abstractions {
public static void main(String[] args) {
    Car car = new electricCar();
    car.start();
    car.accelerate();
    car.brake();
    Car car2 = new fuelCar();
    car2.start();
    car2.accelerate();
    car2.brake();
}  
}
abstract class Car {
    void start(){
        System.out.println("Car Started!");
    }
   abstract void accelerate();
    abstract void brake();
}
class fuelCar extends Car{
    @Override
    void accelerate(){
        System.out.println("Fuel Car is Accelerating");
    }
    @Override
    void brake(){
        System.out.println("Fuel car is Stopping");
    }
}
class electricCar extends Car{
    @Override
    void accelerate(){
        System.out.println("Electric Car is Accelerating");
    }
    @Override
    void brake(){
        System.out.println("Electric Car is Braking");
    }
}
/*
Concrete classes
types of absract ; low level > concrete classes + main class 
 high level > abstract classes + interface
*/