// Program:- Calculate Area Using Method

import java.util.Scanner;

public class Area {

    double areaCircle(double r) {
        return 3.14 * r * r;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Radius: ");

        double radius = sc.nextDouble();

        Area obj = new Area();

        System.out.println("Area = " +obj.areaCircle(radius));

        sc.close();
    }
}