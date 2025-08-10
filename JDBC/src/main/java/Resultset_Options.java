import java.sql.*;

public class Resultset_Options {

  public static final String URL = "jdbc:mysql://localhost:3306/studentdb";
  public static final String USERNAME = "root";
  public static final String PASSWORD = "zeel#2865";

  private Connection conn;
  private Statement stmt;
  private ResultSet rs;

  public Resultset_Options() throws Exception {
    Class.forName("com.mysql.cj.jdbc.Driver");
    conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

    // Create scrollable, updatable statement
    stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
    rs = stmt.executeQuery("SELECT * FROM student");
  }

  // READ all rows
  public void readAll() throws SQLException {
      rs.beforeFirst();
    System.out.println("Reading all rows:");
    while (rs.next()) {
      printCurrentRow();
    }
  }

  // PRINT current row helper
  private void printCurrentRow() throws SQLException {
    int id = rs.getInt("id");
    String name = rs.getString("name");
    String course = rs.getString("course");
    System.out.println("ID: " + id + ", Name: " + name + ", Course: " + course);
  }

  // MOVE cursor example
  public void moveToRow(int rowNumber) throws SQLException {
    if (rs.absolute(rowNumber)) {
      System.out.println("Moved to row " + rowNumber + ":");
      printCurrentRow();
    } else {
      System.out.println("Row " + rowNumber + " does not exist.");
    }
  }

  // UPDATE current row example
  public void updateCurrentRow(String newName) throws SQLException {
    if (!rs.isAfterLast() && !rs.isBeforeFirst()) {
      rs.updateString("name", newName);
      rs.updateRow();
      System.out.println("Updated current row name to " + newName);
    } else {
      System.out.println("Cursor is not on a valid row.");
    }
  }

  // INSERT new row example
  public void insertRow(int id, String name, String course) throws SQLException {
    rs.moveToInsertRow();
    rs.updateInt("id", id);
    rs.updateString("name", name);
    rs.updateString("course", course);
    rs.insertRow();
    rs.moveToCurrentRow();
    System.out.println("Inserted new row: ID=" + id + ", Name=" + name + ", Course=" + course);
  }

  // DELETE current row example
  public void deleteCurrentRow() throws SQLException {
    if (!rs.isAfterLast() && !rs.isBeforeFirst()) {
      rs.deleteRow();
      System.out.println("Deleted current row.");
    } else {
      System.out.println("Cursor is not on a valid row.");
    }
  }

  // CLOSE resources
  public void close() {
    try {
      if (rs != null) rs.close();
    } catch (Exception e) {
    }
    try {
      if (stmt != null) stmt.close();
    } catch (Exception e) {
    }
    try {
      if (conn != null) conn.close();
    } catch (Exception e) {
    }
  }

  public static void main(String[] args) {
    try {
      Resultset_Options ro = new Resultset_Options();

      ro.readAll(); // Read all rows

      ro.moveToRow(2); // Move to 2nd row

      ro.updateCurrentRow("UpdatedName"); // Update name of current row

      ro.insertRow(99, "New Student", "Python"); // Insert new row

      ro.moveToRow(99); // Attempt to move to inserted row (won't work by id, only row number)

      ro.readAll(); // Read all rows again to show update and insert

      ro.moveToRow(3);
      ro.deleteCurrentRow(); // Delete 3rd row

      ro.readAll(); // Read all rows again to show deletion

      ro.close();

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
