package Arraylist;
import java.util.*;
public class ComparatorTutorial {
    public static void main(String[] args){
        List<String> list=new ArrayList<>();
        list.add("apple");
        list.add("pineapple");
        list.add("banana");
        list.add("kiwi");
        list.add("watermelon");
        list.add("strawberry");
        System.out.println("list before  sorting"+list);
        Comparator <String> c1=new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.length()>o2.length())
                {
                    return 1;
                }
                else
                    return -1;
            }
        };
        Collections.sort(list,c1);
    System.out.println("After sorting");
    System.out.println(list);
    }
}
