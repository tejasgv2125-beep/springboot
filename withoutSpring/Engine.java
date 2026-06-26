package withoutSpring;

public class Engine {
    public void start(){
        System.out.println("engine started");
    }
}
class Car{
    private Engine engine;
    public Car(){
        this.engine=new Engine();
    }
    public void drive(){
        engine.start();
        System.out.println("Driving");
    }
}
class main{
    public static void main(String[] args){
        Car car=new Car();
        car.drive();
    }
}