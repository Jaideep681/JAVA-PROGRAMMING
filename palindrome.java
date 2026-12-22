
import java.util.Scanner;

public class palimdrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number: ");
        int num=sc.nextInt();
        int reverse=0,original=num;
        while (num!=0) {
            int digit=num%10;
            reverse=reverse*10+digit;
            num/=10;
        }
        if (original==reverse) {
            System.out.println(original+" is a palimdrome number");
        } else {
            System.out.println(original+" is a non-palimdrome number");
        }
        sc.close();
    }
}