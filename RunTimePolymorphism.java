//Method Overriding

class Animal{
    void sound(){
        System.out.println("Hi, I'm Animal..");
    }
}

class Dog extends Animal{
    @Override                       // Visual anchor: explicitly marks this as overridden
    void sound(){
        System.out.println("Hi, I'm Dog!!");
    }
}

class Cat extends Animal{
    @Override                       // Visual anchor: explicitly marks this as overridden
    void sound(){
        System.out.println("Hi, I'm Cat!!");
    }
}

public class RunTimePolymorphism {
    public static void main(String[] args) {
        // UPCASTING: Parent class reference pointing to Child objects
        Dog myDog=new Dog();
        Cat myCat=new Cat();
        // JVM determines the method to run at runtime based on the actual object type
        myDog.sound();
        myCat.sound();
    }
}
/*If not uses of @Override then in main method will works as a direct invocation */