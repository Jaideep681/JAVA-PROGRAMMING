import java.util.Scanner;

public class Takinginputfromuser {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter user name: ");
        String name=sc.nextLine();
        System.out.println("User name: "+name);
        sc.close();
    }
}