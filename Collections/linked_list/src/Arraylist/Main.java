package Arraylist;

import java.util.*;

public class Main {
  public static void main(String[] args) {
    Employee employee;
    List<Employee> list = new ArrayList<>();

    while (true) {
      System.out.println("Menu");
      System.out.println("Option 1: Add Employee");
      System.out.println("Option 2: Remove Employee");
      System.out.println("Option 3:- Update Employee Details");
      System.out.println("Option 4:Display Employees");
      System.out.println("option 5: Exit....");
      Scanner sc = new Scanner(System.in);
      int option = sc.nextInt();
      switch (option) {
        case 1:
          {
            System.out.println("Enter Id ");
            int id = sc.nextInt();
            System.out.println("Enter Name:");
            String Name = sc.next();
            System.out.println("Enter salary :-");
            String sallary = sc.next();
            Employee employee1 = new Employee(id, Name, sallary);
            list.add(employee1);
            break;
          }

        case 2:
          {
            if (list.isEmpty()) {
              System.out.println("No employees to remove");
            } else {
              System.out.println("Enter id of Employee you want to remove");
              int id = sc.nextInt();
              ListIterator<Employee> itr = list.listIterator();
              while (itr.hasNext()) {
                Employee employee1 = itr.next();
                if (employee1.getId() == id) {
                  itr.remove();
                }
                else
                {
                  System.out.println("No such id were found to remove,enter valid id");
                }
              }
            }
            break;
          }
        case 3:
          {
            if (list.isEmpty()) {
              System.out.println("No employees to Update");
            } else {
              System.out.println("Enter id of Employee you want to Update");
              int id = sc.nextInt();
              ListIterator<Employee> itr = list.listIterator();
              while (itr.hasNext()) {
                Employee employee1 = itr.next();
                if (employee1.getId() == id) {
                  System.out.println("Enter New Id");
                  employee1.setId(sc.nextInt());
                  System.out.println("Enter New Name");
                  employee1.setName(sc.next());
                  System.out.println("Enter New Salary");
                  employee1.setSalary(sc.next());
                }
                else
                {
                  System.out.println("No such id were found to Update,enter valid id");
                }
              }
            }
            break;
          }
        case 4:
        {
            if (list.isEmpty())
            {
              System.out.println("No Employees to display");
            }
            else
            {
              for (Employee employee1 : list) {
                System.out.println(employee1);
              }
            }
          break;
        }
        case 5:
        {
          System.exit(1);
        }
        default:
        {
            System.out.println("Enter Valid Number");
            break;
        }
      }
    }
  }
}
