import java.util.Scanner;

public class Largesttwonumbers {    /*Using user input */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number1: ");
        int num1=sc.nextInt();
        System.out.print("Enter number2: ");
        int num2=sc.nextInt();
        if(num1<num2){
            System.out.println("Number 2 is greater");
        }
        else if (num1>num2) {
            System.out.println("Number 2 is greater");
        }
        else{
            System.out.println("Number 1 & Number 2 both are equal");
        }
        sc.close();
    }
}
