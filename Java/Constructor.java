/*Program:- Constructor example*/

public class Constructor {

    int rollNo;
    String name;

    Constructor() {
        rollNo = 101;
        name = "Rahul";
    }

    void display() {
        System.out.println(rollNo);
        System.out.println(name);
    }

    public static void main(String[] args) {

        Constructor s1=new Constructor();

        s1.display();
    }
}