import java.util.Scanner;
public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter any String: ");
        String str=sc.nextLine();
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            reverse+=str.charAt(i);
        }
        System.out.println("Reverse = "+reverse);
        if(str.equals(reverse)){
            System.out.println(str+" is a Palindrome String");
        }
        else{
            System.out.println(str+" is not a Palindrome String");
        }
        sc.close();
    }
}
