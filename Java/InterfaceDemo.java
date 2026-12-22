// Program: Interface example:-

interface Printable {

    void print();
}

class Student implements Printable {

    public void print() {
        System.out.println("Printing Student Details!!");
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        Student s = new Student();

        s.print();
    }
}