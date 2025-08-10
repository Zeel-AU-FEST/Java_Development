package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App
{
    public static void main( String[] args )
    {

        Student student=new Student();
        student.setName("zeel");
        student.setCity("kadi");
        student.setCourse("Java");
        System.out.println(student);
        ObjectMapper m1=new ObjectMapper();
        try {
            String s = m1.writeValueAsString(student);
            System.out.println(s);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
