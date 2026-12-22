import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter palindrome number: ");
        int num=sc.nextInt();
        int temp=num;
        int reverse=0;
        while(num!=0){
            int digit=num%10;
            reverse=reverse*10+digit;
            num/=10;
        }
        System.out.println("Reverse Number: "+reverse);
        if(temp==reverse){
            System.out.println(temp+" is a Palindrome Number");
        }
        else{
            System.out.println(temp+" is a non-Palindrome Number");
        }
        sc.close();
    }
}