// Display a file with line numbers:- 

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class DisplayFileWithLineNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String filename = sc.nextLine();

        int lineNumber = 1;

        try (BufferedReader br = new BufferedReader(
                new FileReader(filename))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(lineNumber + ": " + line);
                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("Error reading file: "
                               + e.getMessage());
        }

        sc.close();
    }
}