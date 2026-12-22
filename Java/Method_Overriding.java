// Program:- Method overriding:-
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog is barking!");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat sounds Meow!");
    }
}

public class Method_Overriding {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        Cat c = new Cat();
        a.sound();
        d.sound();
        c.sound();
    }
}
