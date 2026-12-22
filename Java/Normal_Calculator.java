import java.util.Scanner;

public class Normal_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.print("1. Addition\t2. Subtraction\t3. Multiplication\t4. Division\t0. Exit: \n");
            System.out.print("Enter your choice: \n");
            choice = sc.nextInt();
            switch (choice) {
            case 1:
                System.out.println("It is an Addition Program:\n");
                System.out.print("Enter 1st number: ");
                int num1 = sc.nextInt();
                System.out.print("Enter 2nd number: ");
                int num2 = sc.nextInt();
                int add = num1 + num2;
                System.out.println("Addition of " + num1 + " & " + num2 + " is " + add + "\n");
                break;
            case 2:
                System.out.println("It is a Subtraction Program:\n");
                System.out.print("Enter 1st number: ");
                int num3 = sc.nextInt();
                System.out.print("Enter 2nd number: ");
                int num4 = sc.nextInt();
                int sub = num3 - num4;
                System.out.println("Subtraction of " + num3 + " & " + num4 + " is " + sub + "\n");
                break;
            case 3:
                System.out.println("It is a Multiplication Program:\n");
                System.out.print("Enter 1st number: ");
                int num5 = sc.nextInt();
                System.out.print("Enter 2nd number: ");
                int num6 = sc.nextInt();
                int mul = num5 * num6;
                System.out.println("Multiplication of " + num5 + " & " + num6 + " is " + mul + "\n");
                break;
            case 4:
                System.out.println("It is a Division Program:\n");
                System.out.print("Enter 1st number: ");
                int num7 = sc.nextInt();
                int num8;
                do{
                    System.out.print("Enter 2nd number(don't enter 0): ");
                    num8=sc.nextInt();
                    if(num8==0){
                        System.out.println("Divide by 0 is not possible! Please enter a non-zero number.");
                    }
                }while(num8==0);
                double div = (double) num7 / num8;
                System.out.println("Division of " + num7 + " & " + num8 + " is " + div + "\n");
                break;
            case 0:
                System.out.println("Exiting...\n");
                break;
            default:
                System.out.println("Wrong choice! Try again...\n");
                break;
            }
        } while (choice != 0);
        sc.close();
    }
}