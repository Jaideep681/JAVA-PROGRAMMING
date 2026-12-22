/*Program:- Parameterized constructor*/

public class Parameterized_Constructor {

    int rollNo;
    String name;

    Parameterized_Constructor(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo);
        System.out.println(name);
    }

    public static void main(String[] args) {

        Parameterized_Constructor s1 = new Parameterized_Constructor(101, "Rahul");
        Parameterized_Constructor s2 = new Parameterized_Constructor(102, "Amit");

        s1.display();
        s2.display();
    }
}