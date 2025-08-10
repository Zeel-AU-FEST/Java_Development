import java.sql.*;
import java.util.*;

public class Trying_Options {

    public static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    public static final String Password = "zeel#2865";
    public static final String Username = "root";

    // CREATE
    public static void create(ResultSet resultSet, Scanner sc) throws SQLException {
        resultSet.moveToInsertRow();

        System.out.print("Enter ID: ");
        resultSet.updateInt("id", sc.nextInt());

        System.out.print("Enter Name: ");
        resultSet.updateString("name", sc.next());

        System.out.print("Enter Course: ");
        resultSet.updateString("course", sc.next());

        resultSet.insertRow();
        resultSet.moveToCurrentRow();
        System.out.println("✅ Row inserted.\n");
    }

    // UPDATE
    public static void update(ResultSet resultSet, Scanner sc) throws SQLException {
        System.out.print("Enter row number to update: ");
        int row = sc.nextInt();

        if (resultSet.absolute(row)) {
            System.out.print("New ID: ");
            resultSet.updateInt("id", sc.nextInt());

            System.out.print("New Name: ");
            resultSet.updateString("name", sc.next());

            System.out.print("New Course: ");
            resultSet.updateString("course", sc.next());

            resultSet.updateRow();
            System.out.println("✅ Row updated.\n");
        } else {
            System.out.println("❌ Invalid row number.\n");
        }
    }

    // READ
    public static void read_operation(ResultSet resultSet) throws SQLException {
        resultSet.beforeFirst(); // Reset cursor
        System.out.println("\n📄 All Records:");
        int rowNum = 1;
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            String course = resultSet.getString("course");
            System.out.println(rowNum++ + ". ID: " + id + ", Name: " + name + ", Course: " + course);
        }
        System.out.println();
    }

    // DELETE
    public static void delete_operation(ResultSet resultSet, Scanner sc) throws SQLException {
        System.out.print("Enter row number to delete: ");
        int row = sc.nextInt();

        if (resultSet.absolute(row)) {
            resultSet.deleteRow();
            System.out.println("✅ Row deleted.\n");
        } else {
            System.out.println("❌ Invalid row number.\n");
        }
    }

    public static void main(String[] args) {
        try (
                Connection connection = DriverManager.getConnection(URL, Username, Password);
                Statement statement = connection.createStatement(
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );
                Scanner sc = new Scanner(System.in)
        ) {
            String query = "SELECT * FROM student;";
            ResultSet resultSet = statement.executeQuery(query);

            while (true) {
                System.out.println("==== MENU ====");
                System.out.println("1. Create (Insert)");
                System.out.println("2. Read (View)");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        create(resultSet, sc);
                        break;
                    case 2:
                        read_operation(resultSet);
                        break;
                    case 3:
                        update(resultSet, sc);
                        break;
                    case 4:
                        delete_operation(resultSet, sc);
                        break;
                    case 5:
                        System.out.println("👋 Exiting...");
                        resultSet.close();
                        statement.close();
                        connection.close();
                        return;
                    default:
                        System.out.println("❌ Invalid choice. Try again.\n");
                }

                // Reset the cursor after each operation
                resultSet = statement.executeQuery(query);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
