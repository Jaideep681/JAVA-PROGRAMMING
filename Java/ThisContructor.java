// Program:- Constructor using 'this' keyword

public class ThisContructor {

    int rollNo;
    String name;

    ThisContructor(int rollNo, String name) {

        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {

        System.out.println("Roll No = " + rollNo);
        System.out.println("Name = " + name);
    }

    public static void main(String[] args) {

        ThisContructor s1 = new ThisContructor(101, "Rahul");

        s1.display();
    }
}