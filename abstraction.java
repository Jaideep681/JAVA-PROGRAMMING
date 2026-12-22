//ABSTRACTION METHOD
//Abstract Parent Class
abstract class Vehicle{
    //Abstract Method (no body): It can always implemented in its sub-classes
    abstract void startengine();
    //Concrete Method: It can be accessed by all its sub-classes
    void engine_sound(){
        System.out.println("Beep...Beep");
    }
}
class Boat extends Vehicle{
    @Override
    void startengine(){
        System.out.println("Boat: Engine Started...");
    }
}
class Car extends Vehicle{
    @Override
    void startengine(){
        System.out.println("Car: Engine Started...");
    }
}
public class abstraction {
    public static void main(String[] args) {
        Boat boat=new Boat();
        Car car=new Car();
        //Boat Engine
        boat.startengine();
        boat.engine_sound();
        System.out.println("\n\n");
        //Car Engine
        car.startengine();
        car.engine_sound();
        System.out.println();
    }
}
