import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {
  public static final String URL = "jdbc:mysql://localhost:3306/studentdb";
  public static final String username = "root";
  public static final String password = "zeel#2865";

  public static void main(String[] args) {
    try {
      // Optional: Load driver
      Class.forName("com.mysql.cj.jdbc.Driver");

      // Connect to DB
      Connection connection = DriverManager.getConnection(URL, username, password);

      // Scroll-sensitive (but MySQL may ignore it)
      Statement statement =
          connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

      // Run query
      ResultSet rs = statement.executeQuery("SELECT * FROM student");

      // 🔁 Wait for 15 seconds so you can manually update data
      System.out.println("🕒 Waiting for 15 seconds... GO UPDATE THE DB RECORD NOW.");
      Thread.sleep(15000); // 15 seconds pause

      // Reset cursor to start
      rs.beforeFirst();

      // Print the values
      System.out.println("📄 Printing updated data:");
      while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String course = rs.getString("course");
        System.out.println("ID: " + id + ", Name: " + name + ", Course: " + course);
      }
      System.out.println();

      // Clean up
      connection.close();

    } catch (Exception e) {
      System.out.println(" Error: " + e.getMessage());
    }
  }
}
