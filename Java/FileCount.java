import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String filename = sc.nextLine();

        int characters = 0;
        int lines = 0;
        int words = 0;

        try (BufferedReader br = new BufferedReader(
                new FileReader(filename))) {

            String line;

            while ((line = br.readLine()) != null) {
                lines++;

                characters += line.length();

                String trimmed = line.trim();

                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }

            System.out.println("Characters: " + characters);
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}