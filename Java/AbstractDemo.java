// Program:- Abstract Class:-

abstract class Shape {

    abstract void draw();
}

class Circle extends Shape {

    void draw() {
        System.out.println("Drawing Circle!");
    }
}

public class AbstractDemo {

    public static void main(String[] args) {

        Shape c = new Circle();

        c.draw();
    }
}