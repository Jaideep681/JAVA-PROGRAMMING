// Program:- Hierarchical inheritance 

class Shape {

    void display() {
        System.out.println("This is Shape");
    }
}

class Circle extends Shape {

    void circleArea() {
        System.out.println("Circle Area");
    }
}

class Rectangle extends Shape {

    void rectangleArea() {
        System.out.println("Rectangle Area");
    }
}

public class Hierarchical {

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.display();
        c.circleArea();

        r.display();
        r.rectangleArea();
    }
}