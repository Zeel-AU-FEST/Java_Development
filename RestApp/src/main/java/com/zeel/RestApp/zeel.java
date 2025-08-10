package com.zeel.RestApp;

import java.util.LinkedList;
import java.util.List;

public class zeel {
    public static void main(String[] args){
        List<String> student=new LinkedList<>();
        student.add("zeel");
        student.add("Dwij");

        student.add(2,"XYZ");
        student.remove(1);

        for (String l:student)
        {
            System.out.println(l);
        }
  }
}
