
import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int num=sc.nextInt();
        long a=0,b=1;
        for (int i = 1; i <=num; i++) {
            System.out.print(a+" ");
            long c=a+b;
            a=b;
            b=c;
        }
        sc.close();
    }
}
