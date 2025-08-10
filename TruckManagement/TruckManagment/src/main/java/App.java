import java.util.List;
import java.util.Scanner;

public class App {

  public static void main(String[] args) {
    TruckService truckService = new TruckService();
    Scanner sc = new Scanner(System.in);

    while (true) {
      System.out.println("\n=== Truck Management Menu ===");
      System.out.println("1. Add Truck");
      System.out.println("2. View All Trucks");
      System.out.println("3. Get Truck by ID");
      System.out.println("4. Update Truck");
      System.out.println("5. Delete Truck");
      System.out.println("6. Exit");
      System.out.print("Enter choice: ");
      int choice = sc.nextInt();

      switch (choice) {
        case 1:
          System.out.print("Enter Name: ");
          String name = sc.next();
          System.out.print("Enter Model: ");
          String model = sc.next();
          System.out.print("Enter Capacity: ");
          int capacity = sc.nextInt();
          System.out.print("Enter Driver Name: ");
          String driver = sc.next();
          Truck newTruck = new Truck(name, model, capacity, driver);
          truckService.addTruck(newTruck);
          break;

        case 2:
          List<Truck> trucks = truckService.getAllTrucks();
          if (trucks.isEmpty()) {
            System.out.println("No trucks found.");
          } else {
            for (Truck truck : trucks) {
              System.out.println(truck);
            }
          }
          break;

        case 3:
          System.out.print("Enter Truck ID to fetch: ");
          int id = sc.nextInt();
          try {
            Truck truck = truckService.getTruckById(id);
            if (truck.getName() != null) {
              System.out.println(truck);
            } else {
              System.out.println("Truck not found.");
            }
          } catch (Exception e) {
            System.out.println("Error: Truck not found or DB issue.");
          }
          break;

        case 4:
          System.out.print("Enter Truck ID to update: ");
          int uid = sc.nextInt();
          try {
            Truck truck = truckService.getTruckById(uid);
            if (truck.getName() == null) {
              System.out.println("Truck not found.");
              break;
            }
            System.out.println("Current: " + truck);

            System.out.print("New Name: ");
            truck.setName(sc.next());
            System.out.print("New Model: ");
            truck.setModel(sc.next());
            System.out.print("New Capacity: ");
            truck.setCapacity(sc.nextInt());
            System.out.print("New Driver Name: ");
            truck.setDriver_name(sc.next());

            TruckService.update_truck(truck);
          } catch (Exception e) {
            System.out.println("Error: Truck not found or DB issue.");
          }
          break;

        case 5:
          System.out.print("Enter Truck ID to delete: ");
          int delId = sc.nextInt();
          truckService.deleteTruck(delId);
          break;

        case 6:
          System.out.println("Exiting...");
          sc.close();
          return;

        default:
          System.out.println("Invalid choice.");
      }
    }
  }
}
