
class Animal{
    String name="Barky";
    void eat(){
        System.out.println("Eat Padigree...");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Barking!!");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Dog myDog=new Dog();
        /*myDog.name="Barky";*/
        System.out.println(myDog.name);
        myDog.eat();
        myDog.bark();
    }
}
