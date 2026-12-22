// Program:-  Employee class

public class Employee {

    int empId;
    String empName;
    double salary;

    void getData(int id, String name, double sal) {

        empId = id;
        empName = name;
        salary = sal;
    }

    void display() {

        System.out.println("ID : " + empId);
        System.out.println("Name : " + empName);
        System.out.println("Salary : " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.getData(1, "Rahul", 50000);

        e1.display();
    }
}