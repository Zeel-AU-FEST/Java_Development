import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TruckService {
  public void addTruck(Truck truck) {
    String query = "insert into Truck (name,model,capacity,driver_name) values(?,?,?,?)";
    try {
      Connection connection = DBConnection.getConnection();
      PreparedStatement preparedStatement = connection.prepareStatement(query);
      preparedStatement.setString(1, truck.getName());
      preparedStatement.setString(2, truck.getModel());
      preparedStatement.setInt(3, truck.getCapacity());
      preparedStatement.setString(4, truck.getDriver_name());

      int rowupdated = preparedStatement.executeUpdate();
      System.out.println(rowupdated + "Row Inserted");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public Truck getTruckById(int id) {
    String query = "SELECT * FROM Truck WHERE id=?";
    Truck truck = new Truck();
    try (Connection connection = DBConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
      preparedStatement.setInt(1, id);
      ResultSet resultSet = preparedStatement.executeQuery();

      if (resultSet.next()) {
        truck.setId(resultSet.getInt("id"));
        truck.setName(resultSet.getString("name"));
        truck.setModel(resultSet.getString("model"));
        truck.setCapacity(resultSet.getInt("capacity"));
        truck.setDriver_name(resultSet.getString("driver_name"));
      } else {
        return null; //  No row found
      }

    } catch (SQLException e) {
      e.printStackTrace();
      return null;
    }
    return truck;
  }

  public static void update_truck(Truck truck) {
    String query = "update truck set name=? , model=? , capacity=? , driver_name=? where id=?";
    Connection connection = DBConnection.getConnection();
    try {
      PreparedStatement preparedStatement = connection.prepareStatement(query);
      preparedStatement.setString(1, truck.getName());
      preparedStatement.setString(2, truck.getModel());
      preparedStatement.setInt(3, truck.getCapacity());
      preparedStatement.setString(4, truck.getDriver_name());
      preparedStatement.setInt(5, truck.getId());

      int i = preparedStatement.executeUpdate();
      System.out.println("Updation done");
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public List<Truck> getAllTrucks() {
    String query = "select*from Truck";
    List<Truck> trucks = new ArrayList<Truck>();
    Connection connection = DBConnection.getConnection();
    try {
      PreparedStatement preparedStatement = connection.prepareStatement(query);
      Statement statement = connection.createStatement();
      ResultSet resultSet = statement.executeQuery(query);

      while (resultSet.next()) {
        Truck truck = new Truck();
        truck.setId(resultSet.getInt("id"));
        truck.setName(resultSet.getString("name"));
        truck.setModel(resultSet.getString("model"));
        truck.setCapacity(resultSet.getInt("capacity"));
        truck.setDriver_name(resultSet.getString("driver_name"));

        trucks.add(truck);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }

    return trucks;
  }

  public void deleteTruck(int id) {
    String query = "DELETE FROM Truck WHERE id=?";
    try (Connection connection = DBConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
      preparedStatement.setInt(1, id);
      int rowsDeleted = preparedStatement.executeUpdate();
      if (rowsDeleted > 0) {
        System.out.println(" Truck deleted successfully.");
      } else {
        System.out.println(" No truck found with the given ID.");
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }
}
