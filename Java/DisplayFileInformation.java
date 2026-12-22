// Display File information:-

import java.io.File;
import java.util.Scanner;

public class DisplayFileInformation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name or path: ");
        String path = sc.nextLine();

        File file = new File(path);

        System.out.println("Exists: " + file.exists());

        if (file.exists()) {
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());

            System.out.println("Type: " +
                    (file.isDirectory() ? "Directory" : file.isFile() ? "Regular file" : "Other"));

            System.out.println("Length: " +
                    (file.isFile() ? file.length() + " bytes"
                            : "Not a regular file"));
        }

        sc.close();
    }
}