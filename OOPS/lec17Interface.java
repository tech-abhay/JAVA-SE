public class lec17Interface {
    public static void main(String[] args) {
        Car car = new electricCar();
        car.start();
        car.brake();
        car.accelerate();
        Car car2 = new fuelCar();
        car2.start();
        car2.accelerate();
        car2.brake();
    }
}
interface Car{
    void start();

    void accelerate();

    void brake();
}
class fuelCar implements Car{
    @Override
    public void accelerate(){
        System.out.println("Fuel Car is Accelerating");
    }
    @Override
    public void brake(){
        System.out.println("Fuel car is Stopping");
    }
    @Override
    public void start(){
        System.out.println("Fuel Car has Started!");
    }
}
class electricCar implements Car{
    @Override
    public void accelerate(){
        System.out.println("Electric Car is Accelerating");
    }
    @Override
    public void brake(){
        System.out.println("Electric Car is Braking");
    }
    @Override
    public void start(){
        System.out.println("Electric car is Started!");
    }
}
