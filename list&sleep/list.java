import java.util.*;
public class list {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        for (int i = 1; i < 6; i++) {
            list.add(i);
        }
        System.out.println(list);
        System.out.println("Enter index to remove");
        Scanner sc =new Scanner(System.in);
        int index= sc.nextInt();
        if (index<= list.size()-1)
        {
            list.remove(index);
            System.out.println(list);
        }
        else
        {
            System.out.println("Enter correct index");
        }
    }
}

