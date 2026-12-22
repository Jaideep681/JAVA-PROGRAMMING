/*Program:- Method with return value*/

import java.util.Scanner;

public class Addition {

    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        Addition obj = new Addition();

        int result = obj.add(a, b);

        System.out.println("Sum = " + result);

        sc.close();
    }
}