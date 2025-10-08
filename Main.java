import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection conn = DB.getConnection();

        if (conn == null) {
            System.out.println("Connection failed. Exiting...");
            return;
        }

        while (true) {
            System.out.println("\n==== STUDENT DATABASE MENU ====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter grade: ");
                        String grade = sc.nextLine();

                        String insertQuery = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
                        PreparedStatement ps = conn.prepareStatement(insertQuery);
                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, grade);
                        ps.executeUpdate();
                        System.out.println("✅ Student added successfully!");
                        break;

                    case 2:
                        String selectQuery = "SELECT * FROM students";
                        Statement st = conn.createStatement();
                        ResultSet rs = st.executeQuery(selectQuery);

                        System.out.println("\n--- Student List ---");
                        while (rs.next()) {
                            int id = rs.getInt("id");
                            String n = rs.getString("name");
                            int a = rs.getInt("age");
                            String g = rs.getString("grade");
                            System.out.println(id + " | " + n + " | " + a + " | " + g);
                        }
                        break;

                    case 3:
                        conn.close();
                        System.out.println("👋 Exiting...");
                        return;

                    default:
                        System.out.println("❌ Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
