// Program:- Student inherits person

class Person {

    String name = "Rahul";

    void displayName() {
        System.out.println("Name : " + name);
    }
}

class Student extends Person {

    int rollNo = 101;

    void displayRoll() {
        System.out.println("Roll No : " + rollNo);
    }
}

public class Student_inherits_person {

    public static void main(String[] args) {

        Student s = new Student();

        s.displayName();
        s.displayRoll();
    }
}