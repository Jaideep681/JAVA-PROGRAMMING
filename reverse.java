
import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        long num = sc.nextLong();
        long reverse = 0,original=num;
        while (num != 0) {
            long digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
        }
        if (original != 0) {
            System.out.println("Reverse of " + original + " is " + reverse);
        } else {
            System.out.println("The number is " + original + ". Please try again...");
        }
        sc.close();
    }
}
