
import java.util.Scanner;

public class fact {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int num=sc.nextInt();
        int i=1,fact=1;
        for (; i <=num; i++) {
            fact*=i;
        }
        System.out.println("Factorial of "+num+" is "+fact);
        sc.close();
    }
}
