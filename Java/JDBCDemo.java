/*Step :1-

CREATE DATABASE javalab;
USE javalab;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    marks DOUBLE
);
 
Step 2:- 
*/
import java.sql.*;
import java.util.Scanner;

public class JDBCDemo {

    static final String URL =
        "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in)
        ) {
            int choice;

            do {
                System.out.println("\n1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1: {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        String sql =
                            "INSERT INTO students VALUES (?, ?, ?)";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {
                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setDouble(3, marks);
                            ps.executeUpdate();
                        }

                        System.out.println("Student added.");
                        break;
                    }

                    case 2: {
                        String sql = "SELECT * FROM students";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {

                            while (rs.next()) {
                                System.out.println(
                                    rs.getInt("id") + " " +
                                    rs.getString("name") + " " +
                                    rs.getDouble("marks"));
                            }
                        }
                        break;
                    }

                    case 3: {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        double marks = sc.nextDouble();

                        String sql =
                            "UPDATE students SET marks=? WHERE id=?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {
                            ps.setDouble(1, marks);
                            ps.setInt(2, id);

                            int rows = ps.executeUpdate();
                            System.out.println(
                                rows > 0 ? "Updated." : "ID not found.");
                        }
                        break;
                    }

                    case 4: {
                        System.out.print("Enter ID to delete: ");
                        int id = sc.nextInt();

                        String sql =
                            "DELETE FROM students WHERE id=?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {
                            ps.setInt(1, id);

                            int rows = ps.executeUpdate();
                            System.out.println(
                                rows > 0 ? "Deleted." : "ID not found.");
                        }
                        break;
                    }

                    case 0:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 0);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}