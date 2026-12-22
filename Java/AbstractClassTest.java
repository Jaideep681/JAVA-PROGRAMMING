// Abstract class for area calculation:-

abstract class Area {

    abstract double calculateArea();
}

class Circle extends Area {

    double radius = 5;

    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

public class AbstractClassTest {

    public static void main(String[] args) {

        Area c = new Circle();

        System.out.println("Area = " +c.calculateArea());
    }
}