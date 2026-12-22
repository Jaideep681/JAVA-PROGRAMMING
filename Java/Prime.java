
import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        boolean prime = true;
        if (n <= 1) {
            prime = false;
        }
        for (int i = 2; i <= n/2; i++) {
            if(n%i==0){
                prime=false;
                break;
            }
        }
        if(prime){
            System.out.println(n+ " is a Prime Number");
        }
        else{
            System.out.println(n+ " is a Non-Prime Number");
        }
        sc.close();
    }
}
