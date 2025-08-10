package functions;

import java.util.*;

class zeel1 {
  public int add(int a, int b) {
    return a + b;
  }
}

public class zeel {
  public static void main(String[] args) {
    int abc = 15;
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    System.out.println(a);
    System.out.println(abc);
    zeel1 obj = new zeel1();
    System.out.println(obj.add(15, 10));
  }
}

