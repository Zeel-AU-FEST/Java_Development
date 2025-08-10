package pojo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        List<Employee> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        while(true)
        {
            Employee E1=new Employee();
            System.out.println("Enter ID");
            E1.setId(sc.nextInt());
            System.out.println("Enter name");
            E1.setName(sc.next());
            System.out.println("Enter salary");
            E1.setSalary(sc.nextInt());
            System.out.println("enter department");
            E1.setDepartment(sc.nextInt());
            System.out.println("enter location");
            E1.setLocation(sc.next());

            list.add(E1);
            System.out.println("ID");
            System.out.println(E1.getId());
            System.out.println("name");
            System.out.println(E1.getName());
            System.out.println("salary");
            System.out.println(E1.getSalary());
            System.out.println("department");
            System.out.println(E1.getDepartment());
            System.out.println("location");
            System.out.println(E1.getLocation());

            System.out.println("enter choice");
            String choice=sc.next();
            if (choice.equalsIgnoreCase("n")) {
                break;
            }

        }
    }
}
